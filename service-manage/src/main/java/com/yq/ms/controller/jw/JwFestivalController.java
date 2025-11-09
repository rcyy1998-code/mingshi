package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.service.jw.JwFestivalService;
import com.yq.ms.service.jw.JwJwsjService;
import com.yq.ms.vo.JwFestivalVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-节假日 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@RestController
@RequestMapping("/jw-festival")
public class JwFestivalController {

    @Resource
    JwFestivalService jwFestivalService;


    @PostMapping("page")
    public ApiResult page(@RequestBody JwFestivalVo pageVo){
        IPage<JwFestival> page = jwFestivalService.page(pageVo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody JwFestival jwFestival){
        jwFestivalService.add(jwFestival);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody JwFestival jwFestival){
        jwFestivalService.update(jwFestival);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwFestival jwFestival){
        jwFestivalService.delete(jwFestival);
        return  ApiResult.ok();
    }
}

