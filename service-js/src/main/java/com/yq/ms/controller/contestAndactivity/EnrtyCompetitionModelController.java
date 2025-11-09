package com.yq.ms.controller.contestAndactivity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EnrtyCompetitionModel;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.service.contestAndactivity.EnrtyCompetitionModelService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Objects;

/**
 * <p>
 * 比赛报名模版表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/enrtyCompetitionModel")
public class EnrtyCompetitionModelController {
    @Resource
    EnrtyCompetitionModelService enrtyCompetitionModelService;

    /**
     * 比赛报名表详情
     * @param pageVo
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody PageVo pageVo){

        return  ApiResult.success();
    }

}

