package com.yq.ms.mapper.organization;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 机构-支付信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-18
 */
public interface OrganizationPayConfigMapper extends BaseMapper<OrganizationPayConfig> {

    @Select("SELECT * From t_organization_pay_config WHERE organization_id=#{organizationId}")
    OrganizationPayConfig byOrganizationId(Long organizationId);
}
