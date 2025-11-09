package com.yq.ms.service.contestAndactivity.impl;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EnrtyCompetitionModel;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.mapper.contestAndactivity.EnrtyCompetitionModelMapper;
import com.yq.ms.service.contestAndactivity.EnrtyCompetitionModelService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 比赛报名模版表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class EnrtyCompetitionModelServiceImpl extends ServiceImpl<EnrtyCompetitionModelMapper, EnrtyCompetitionModel> implements EnrtyCompetitionModelService {
    @Resource
    EnrtyCompetitionModelMapper enrtyCompetitionModelMapper;


}
