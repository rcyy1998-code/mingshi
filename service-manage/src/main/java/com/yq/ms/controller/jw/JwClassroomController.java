package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroom;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.service.jw.JwClassroomService;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-教室管理 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@RestController
@RequestMapping("/jw-classroom")
public class JwClassroomController {

    @Resource
    JwClassroomService jwClassroomService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<JwClassroom> page = jwClassroomService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody JwClassroom jwClassroom){
        if (jwClassroom.getOrganizationId()==null){
            jwClassroom.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        jwClassroomService.add(jwClassroom);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody JwClassroom jwClassroom){
        jwClassroomService.update(jwClassroom);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwClassroom jwClassroom){
        jwClassroomService.delete(jwClassroom);
        return  ApiResult.ok();
    }
}

