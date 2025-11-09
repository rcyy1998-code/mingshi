package com.yq.ms.service.wx;

import javax.servlet.http.HttpServletRequest;

public interface WxService {
    /**
     *  微信支付回调
     * */
    String callback(HttpServletRequest httpServletRequest);
    /**
     * 微信支付退款回调
     */
    String callbackRefund(HttpServletRequest httpServletRequest);

    String callbackContest(HttpServletRequest httpServletRequest);

    String callbackRefundContest(HttpServletRequest httpServletRequest);

    String callbackActivity(HttpServletRequest httpServletRequest);


    void zfcgcz(String orderCode,Integer payType);
}
