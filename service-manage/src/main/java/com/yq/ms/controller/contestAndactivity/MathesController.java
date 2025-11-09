package com.yq.ms.controller.contestAndactivity;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Mathes;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.service.contestAndactivity.MathesService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 评委打分公式 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/mathes")
public class MathesController {
    @Resource
    MathesService mathesService;

    @PostMapping("list")
    public ApiResult list(){
        List<Mathes> list = mathesService.list();
        return ApiResult.success(list);
    }
}

