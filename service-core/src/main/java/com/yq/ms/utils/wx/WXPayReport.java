package com.yq.ms.utils.wx;

import lombok.extern.log4j.Log4j2;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.BasicHttpClientConnectionManager;
import org.apache.http.util.EntityUtils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * 交易保障
 */
@Log4j2
public class WXPayReport {

    public static class ReportInfo {

        /**
         * 布尔变量使用int。0为false， 1为true。
         */

        // 基本信息
        private final String version = "v1";
        private final String sdk = WXPayConstants.WXPAYSDK_VERSION;
        private final String uuid;  // 交易的标识
        private final long timestamp;   // 上报时的时间戳，单位秒
        private final long elapsedTimeMillis; // 耗时，单位 毫秒

        // 针对主域名
        private final String firstDomain;  // 第1次请求的域名
        private final boolean primaryDomain; //是否主域名
        private final int firstConnectTimeoutMillis;  // 第1次请求设置的连接超时时间，单位 毫秒
        private final int firstReadTimeoutMillis;  // 第1次请求设置的读写超时时间，单位 毫秒
        private final int firstHasDnsError;  // 第1次请求是否出现dns问题
        private final int firstHasConnectTimeout; // 第1次请求是否出现连接超时
        private final int firstHasReadTimeout; // 第1次请求是否出现连接超时

        public ReportInfo(String uuid, long timestamp, long elapsedTimeMillis, String firstDomain, boolean primaryDomain, int firstConnectTimeoutMillis, int firstReadTimeoutMillis, boolean firstHasDnsError, boolean firstHasConnectTimeout, boolean firstHasReadTimeout) {
            this.uuid = uuid;
            this.timestamp = timestamp;
            this.elapsedTimeMillis = elapsedTimeMillis;
            this.firstDomain = firstDomain;
            this.primaryDomain = primaryDomain;
            this.firstConnectTimeoutMillis = firstConnectTimeoutMillis;
            this.firstReadTimeoutMillis = firstReadTimeoutMillis;
            this.firstHasDnsError = firstHasDnsError ? 1 : 0;
            this.firstHasConnectTimeout = firstHasConnectTimeout ? 1 : 0;
            this.firstHasReadTimeout = firstHasReadTimeout ? 1 : 0;
        }

        @Override
        public String toString() {
            return "ReportInfo{" +
                    "version='" + version + '\'' +
                    ", sdk='" + sdk + '\'' +
                    ", uuid='" + uuid + '\'' +
                    ", timestamp=" + timestamp +
                    ", elapsedTimeMillis=" + elapsedTimeMillis +
                    ", firstDomain='" + firstDomain + '\'' +
                    ", primaryDomain=" + primaryDomain +
                    ", firstConnectTimeoutMillis=" + firstConnectTimeoutMillis +
                    ", firstReadTimeoutMillis=" + firstReadTimeoutMillis +
                    ", firstHasDnsError=" + firstHasDnsError +
                    ", firstHasConnectTimeout=" + firstHasConnectTimeout +
                    ", firstHasReadTimeout=" + firstHasReadTimeout +
                    '}';
        }

        /**
         * 转换成 csv 格式
         */
        public String toLineString(String key) {
            String separator = ",";
            Object[] objects = new Object[]{
                    version, sdk, uuid, timestamp, elapsedTimeMillis,
                    firstDomain, primaryDomain, firstConnectTimeoutMillis, firstReadTimeoutMillis,
                    firstHasDnsError, firstHasConnectTimeout, firstHasReadTimeout
            };
            StringBuilder stringBuilder = new StringBuilder();
            for (Object obj : objects) {
                stringBuilder.append(obj).append(separator);
            }
            try {
                String sign = WXPayUtil.HMACSHA256(stringBuilder.toString(), key);
                stringBuilder.append(sign);
                return stringBuilder.toString();
            } catch (Exception ex) {
                return null;
            }

        }

    }

    private static final String REPORT_URL = "http://report.mch.weixin.qq.com/wxpay/report/default";

    private static final int DEFAULT_CONNECT_TIMEOUT_MS = 6 * 1000;
    private static final int DEFAULT_READ_TIMEOUT_MS = 8 * 1000;

    private final LinkedBlockingQueue<String> reportMsgQueue;
    private final WXPayConfig config;

    private volatile static WXPayReport INSTANCE;

    private WXPayReport(final WXPayConfig config) {
        this.config = config;
        reportMsgQueue = new LinkedBlockingQueue<>(config.getReportQueueMaxSize());

        // 添加处理线程
        ExecutorService executorService = Executors.newFixedThreadPool(config.getReportWorkerNum(), runnable -> {
            Thread t = Executors.defaultThreadFactory().newThread(runnable);
            t.setDaemon(true);
            return t;
        });

        if (config.shouldAutoReport()) {
            log.debug("report worker num: {}", config.getReportWorkerNum());
            for (int i = 0; i < config.getReportWorkerNum(); ++i) {
                executorService.execute(() -> {
                    while (true) {
                        // 先用 take 获取数据
                        try {
                            StringBuilder stringBuilder = new StringBuilder();
                            String firstMsg = reportMsgQueue.take();
                            log.debug("get first report msg: {}", firstMsg);
                            String msg;
                            stringBuilder.append(firstMsg); //会阻塞至有消息
                            int remainNum = config.getReportBatchSize() - 1;
                            for (int j = 0; j < remainNum; ++j) {
                                log.debug("try get remain report msg");
                                // msg = reportMsgQueue.poll();  // 不阻塞了
                                msg = reportMsgQueue.take();
                                log.debug("get remain report msg: {}", msg);
                                if (msg == null) {
                                    break;
                                } else {
                                    stringBuilder.append("\n");
                                    stringBuilder.append(msg);
                                }
                            }
                            // 上报
                            String result = WXPayReport.httpRequest(stringBuilder.toString());
                            log.debug(result);
                        } catch (Exception ex) {
                            log.error("report fail. reason: {}", ex.getMessage());
                        }
                    }
                });
            }
        }

    }

    /**
     * 单例，双重校验，请在 JDK 1.5及更高版本中使用
     */
    public static WXPayReport getInstance(WXPayConfig config) {
        if (INSTANCE == null) {
            synchronized (WXPayReport.class) {
                if (INSTANCE == null) {
                    INSTANCE = new WXPayReport(config);
                }
            }
        }
        return INSTANCE;
    }

    public void report(String uuid, long elapsedTimeMillis,
                       String firstDomain, boolean primaryDomain, int firstConnectTimeoutMillis, int firstReadTimeoutMillis,
                       boolean firstHasDnsError, boolean firstHasConnectTimeout, boolean firstHasReadTimeout) {
        long currentTimestamp = WXPayUtil.getCurrentTimestamp();
        ReportInfo reportInfo = new ReportInfo(uuid, currentTimestamp, elapsedTimeMillis,
                firstDomain, primaryDomain, firstConnectTimeoutMillis, firstReadTimeoutMillis,
                firstHasDnsError, firstHasConnectTimeout, firstHasReadTimeout);
        String data = reportInfo.toLineString(config.getKey());
        log.debug("report {}", data);
        if (data != null) {
            reportMsgQueue.offer(data);
        }
    }

    /**
     * http 请求
     */
    private static String httpRequest(String data) throws Exception {
        BasicHttpClientConnectionManager connManager;
        connManager = new BasicHttpClientConnectionManager(
                RegistryBuilder.<ConnectionSocketFactory>create()
                        .register("http", PlainConnectionSocketFactory.getSocketFactory())
                        .register("https", SSLConnectionSocketFactory.getSocketFactory())
                        .build(),
                null,
                null,
                null
        );
        HttpClient httpClient = HttpClientBuilder.create()
                .setConnectionManager(connManager)
                .build();

        HttpPost httpPost = new HttpPost(REPORT_URL);

        RequestConfig requestConfig = RequestConfig.custom().setSocketTimeout(WXPayReport.DEFAULT_READ_TIMEOUT_MS).setConnectTimeout(WXPayReport.DEFAULT_CONNECT_TIMEOUT_MS).build();
        httpPost.setConfig(requestConfig);

        StringEntity postEntity = new StringEntity(data, "UTF-8");
        httpPost.addHeader("Content-Type", "text/xml");
        httpPost.addHeader("User-Agent", WXPayConstants.USER_AGENT);
        httpPost.setEntity(postEntity);

        HttpResponse httpResponse = httpClient.execute(httpPost);
        HttpEntity httpEntity = httpResponse.getEntity();
        return EntityUtils.toString(httpEntity, "UTF-8");
    }
}