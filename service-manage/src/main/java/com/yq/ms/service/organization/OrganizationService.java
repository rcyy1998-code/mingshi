package com.yq.ms.service.organization;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.vo.OrganizationVo;

import java.util.List;

/**
 * <p>
 * 组织/机构表 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface OrganizationService extends IService<Organization> {



    void add(Organization organization);
    void update(Organization organization);
    void delete(Organization organization);

    void audit(Organization organization);
    IPage<Organization> page(OrganizationVo vo);

    List<Organization> cxzxq();

}
