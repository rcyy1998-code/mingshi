package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.service.jw.JwSemesterService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@RestController
@RequestMapping("/jw-semester")
public class JwSemesterController {

    @Resource
    JwSemesterService jwSemesterService;

    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemester jwSemester){
        jwSemester.setCreateUserId(UserThreadLocal.get().getId());
        jwSemester.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        Long add = jwSemesterService.add(jwSemester);
        return  ApiResult.ok().data(add);
    }

    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSemester jwSemester){
        jwSemesterService.delete(jwSemester);
        return  ApiResult.ok();
    }
    @PostMapping("jzpk")
    public ApiResult jzpk(@RequestBody JwSemester jwSemester){
        jwSemester.setCreateUserId(UserThreadLocal.get().getId());
        jwSemester.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        jwSemesterService.jzpk(jwSemester);
        return  ApiResult.ok();
    }
    @PostMapping("bkscpk")
    public ApiResult bkscpk(@RequestBody JwSemester jwSemester){
        jwSemester.setCreateUserId(UserThreadLocal.get().getId());
        jwSemester.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        jwSemesterService.bkscpk(jwSemester);
        return  ApiResult.ok();
    }
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        IPage<JwSemester> page = jwSemesterService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("sckbbmz")
    public ApiResult sckbbmz(@RequestBody JwSemester jwSemester){
        jwSemesterService.sckbbmz(jwSemester);
        return  ApiResult.ok();
    }

    @PostMapping("sckbpk")
    public ApiResult sckbpk(@RequestBody JwSemester jwSemester){
        jwSemesterService.sckbpk(jwSemester);
        return  ApiResult.ok();
    }
    @PostMapping("qxpk")
    public ApiResult qxpk(@RequestBody JwSemester jwSemester){
        jwSemesterService.qxpk(jwSemester);
        return  ApiResult.ok();
    }
    @PostMapping("sypk")
    public ApiResult sypk(@RequestBody JwSemester jwSemester){
        jwSemesterService.sypk(jwSemester);
        return  ApiResult.ok();
    }
}

