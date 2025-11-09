package com.yq.ms.mapper.organization;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.organization.Organization;
import org.apache.ibatis.annotations.Delete;

/**
 * <p>
 * 组织/机构表 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface OrganizationMapper extends BaseMapper<Organization> {

    @Delete("DELETE FROM t_organization WHERE id=#{id}")
    Long sc(Long id);
}
