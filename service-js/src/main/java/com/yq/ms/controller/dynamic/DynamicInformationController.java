package com.yq.ms.controller.dynamic;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.service.dynamic.DynamicInformationService;
import com.yq.ms.vo.DynamicInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 动态-动态信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@RestController
@RequestMapping("/dynamic-information")
public class DynamicInformationController {

    @Resource
    DynamicInformationService dynamicInformationService;
    @PostMapping("page")
    public ApiResult page(@RequestBody DynamicInformationVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<DynamicInformation> page = dynamicInformationService.page(vo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("list")
    public ApiResult list(@RequestBody DynamicInformationVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        List<DynamicInformation> list = dynamicInformationService.list(vo);
        return  ApiResult.ok().data(list);
    }

    @PostMapping("cxsclb")
    public ApiResult cxsclb(){

        List<DynamicInformation> list = dynamicInformationService.cxsclb();
        return  ApiResult.ok().data(list);
    }
    @PostMapping("get")
    public ApiResult get(@RequestBody DynamicInformation dynamicInformation){
        DynamicInformation dynamicInformation1 = dynamicInformationService.get(dynamicInformation.getId());
        return  ApiResult.ok().data(dynamicInformation1);
    }

    @PostMapping("tjzfsl")
    public ApiResult tjzfsl(@RequestBody DynamicInformationVo vo){
        dynamicInformationService.tjzfsl(vo);
        return  ApiResult.ok();
    }
    @PostMapping("tjcksl")
    public ApiResult tjcksl(@RequestBody DynamicInformationVo vo){
        dynamicInformationService.tjcksl(vo);
        return  ApiResult.ok();
    }
}

