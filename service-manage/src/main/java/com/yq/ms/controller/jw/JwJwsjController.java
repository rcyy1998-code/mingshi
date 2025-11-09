package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.entity.jw.JwJwsj;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.service.jw.JwFestivalService;
import com.yq.ms.service.jw.JwJwsjService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-教委时间 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@RestController
@RequestMapping("/jw-jwsj")
public class JwJwsjController {

    @Resource
    JwJwsjService jwJwsjService;


    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        pageVo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        IPage<JwJwsj> page = jwJwsjService.page(pageVo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody JwJwsj jwsj){
        jwsj.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        jwJwsjService.add(jwsj);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody JwJwsj jwsj){
        jwJwsjService.update(jwsj);
        return  ApiResult.ok();
    }
    @PostMapping("updateZt")
    public ApiResult updateZt(@RequestBody JwJwsj jwsj){
        jwJwsjService.updateZt(jwsj);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwJwsj jwsj){
        jwJwsjService.delete(jwsj);
        return  ApiResult.ok();
    }

    @PostMapping("cxqydjwsj")
    public ApiResult cxqydjwsj( ){
        JwJwsj jwsj=new JwJwsj();
        jwsj.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        JwJwsj cxqydjwsj = jwJwsjService.cxqydjwsj(jwsj);
        return  ApiResult.ok().data(cxqydjwsj);
    }
}

