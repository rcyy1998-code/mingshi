package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

import java.util.List;

@Data
public class OrderVo extends PageVo {

    /**
     * 指导教师id
     */
    private Long zdjsId;
    /**
     * 支付方式：1-微信，2-支付宝，3-线下支付
     */
    private Integer payType;
    /**
     * 类型：	1-赛事	2-课程	3-考级商品	4-教辅商品	5-其他商品
     */
    private Integer type;

    /**
     * 收货地址
     * */
    private Long userAddressId;
    private List<OrderDetailsVo> list;/**
     * 备注
     */
    private String remarks;
    private Long userId;

    private String phone;

}

