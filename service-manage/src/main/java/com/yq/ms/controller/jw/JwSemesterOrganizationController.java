package com.yq.ms.controller.jw;


import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwJwsj;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterOrganization;
import com.yq.ms.service.jw.JwSemesterOrganizationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期信息-关联机构 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@RestController
@RequestMapping("/jw-semester-organization")
public class JwSemesterOrganizationController {

    @Resource
    JwSemesterOrganizationService jwSemesterOrganizationService;


    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemester jwSemester){
        jwSemesterOrganizationService.add(jwSemester);
        return  ApiResult.ok();
    }

    @PostMapping("updateName")
    public ApiResult update(@RequestBody JwSemesterOrganization jwSemesterOrganization){
        jwSemesterOrganizationService.updateName(jwSemesterOrganization);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSemesterOrganization jwSemesterOrganization){
        jwSemesterOrganizationService.delete(jwSemesterOrganization);
        return  ApiResult.ok();
    }

    @PostMapping("all")
    public ApiResult all(@RequestBody JwSemesterOrganization jwSemesterOrganization){
        List<JwSemesterOrganization> all = jwSemesterOrganizationService.all(jwSemesterOrganization);
        return  ApiResult.ok().data(all);
    }
}

