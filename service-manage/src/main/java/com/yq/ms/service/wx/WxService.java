package com.yq.ms.service.wx;

import javax.servlet.http.HttpServletRequest;

public interface WxService {
    /**
     *  微信支付回调
     * */
    String callback(HttpServletRequest httpServletRequest);


    void zfcgcz(String orderCode,Integer payType);
}
