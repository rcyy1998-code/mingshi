package com.yq.ms.entity.organization;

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
 * 机构-支付信息
 * </p>
 *
 * @author zh
 * @since 2024-07-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_organization_pay_config")
public class OrganizationPayConfig extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long organizationId;

    private String appId;

    private String keyId;

    private String mchId;


}
