package com.yq.ms.utils.wechat.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "nicosoft.wechat.payment")
public class WeChatPaymentConfiguration {

    private boolean enable;
    private String appId;
    private String mchId;
    private String apiKey;
    private String notifyUrl;
    private String refundNotifyUrl;
    private String domain;

}