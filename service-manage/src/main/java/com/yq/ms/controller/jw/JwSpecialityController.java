package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.service.jw.JwSpecialityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-大类专业 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/jw-speciality")
public class JwSpecialityController {

    @Resource
    JwSpecialityService jwSpecialityService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        if (pageVo.getOrganizationId()==null){
            pageVo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<JwSpeciality> page = jwSpecialityService.page(pageVo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody JwSpeciality jwSpeciality){
        if (jwSpeciality.getOrganizationId()==null){
            jwSpeciality.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        jwSpecialityService.add(jwSpeciality);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody JwSpeciality jwSpeciality){
        jwSpecialityService.update(jwSpeciality);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSpeciality jwSpeciality){
        jwSpecialityService.delete(jwSpeciality);
        return  ApiResult.ok();
    }

    /**
     * 专业管理
     * @param vo
     * @return
     */
    @PostMapping("pages")
    public ApiResult pages(@RequestBody PageVo vo){
        IPage<JwSpeciality> pages  = jwSpecialityService.pages(vo);
        return  ApiResult.success(pages);
    }


}

