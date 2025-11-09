package com.yq.ms.utils.wechat.model;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class WeChatPayRefundParam implements Serializable {

    private static final long serialVersionUID = -3807193806322535367L;

    private String transactionId;
    private String outRefundNo;
    private String totalFee;
    private String refundFee;

}
