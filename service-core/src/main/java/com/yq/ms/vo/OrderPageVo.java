package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

import java.util.Date;

@Data
public class OrderPageVo extends PageVo {
    /**
     * 失效时间
     */
    private Date sxsjTime;

    private Integer payState;


    /**
     * 是否完成：0-否 1-是
     * */
    private Integer sfwc;


    /**
     * 用户可见：0-可见  1-不可见
     */
    private Integer yhkj;
    /**
     * 类型：	1-赛事	2-课程	3-考级商品	4-教辅商品	5-其他商品
     */
//    private Integer type;
    private Integer scdd;
    /**
     * 订单号
     */
    private String orderCode;


    private Long glId;
    private String userName;
    private String userPhone;
    private String spmc;
    private String phone;
    private Integer orderState;
    /**
     * 申请售后中：0-否 1-是
     * */
    private Integer sqshz;
    /**
     * 类型：1-退货  2-换货  3-仅退款
     */
    private Integer shType;
    private Long userId;

    private Integer year;//年
    private Integer month;//月

    private String kssj;
    private String jssj;
    /**
     * 机构id
     */
    private Long organizationId;
    private Integer zcsp;
}
