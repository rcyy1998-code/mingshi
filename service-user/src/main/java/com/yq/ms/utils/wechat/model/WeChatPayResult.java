package com.yq.ms.utils.wechat.model;

import lombok.Data;

import java.io.Serializable;

@Data
public class WeChatPayResult implements Serializable {

    private static final long serialVersionUID = -7556460530161802955L;

    private String codeUrl;
    private String mwebUrl;
    private String prepayId;
    private String appId;
    private String timeStamp;
    private String nonceStr;
    private String signType;
    private String packages;
    private String paySign;
    private String mchId;

}
