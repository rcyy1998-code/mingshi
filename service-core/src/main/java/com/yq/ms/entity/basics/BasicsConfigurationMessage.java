package com.yq.ms.entity.basics;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 基础信息-配置信息
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_basics_configuration_message")
public class BasicsConfigurationMessage extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 类型：	1-弹窗信息	2-条件限制	3-用户报名协议	4-隐私协议	5-报名协议
     */
    private Integer type;

    private String v1;

    private String v2;

    private String v3;

    private String v4;

    private BigDecimal v5;

    /**
     * 详情信息
     */
    private String details;


}
