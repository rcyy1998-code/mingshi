package com.yq.ms.controller.organization;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.service.organization.OrganizationService;
import com.yq.ms.vo.OrganizationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 组织/机构表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/organization")
public class OrganizationController {

    @Resource
    OrganizationService organizationService;


    @PostMapping("page")
    public ApiResult page(@RequestBody OrganizationVo pageVo){
        IPage<Organization> page = organizationService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
}

