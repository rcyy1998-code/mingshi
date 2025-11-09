package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EnrtyCompetitionModel;

/**
 * <p>
 * 比赛报名模版表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface EnrtyCompetitionModelService extends IService<EnrtyCompetitionModel> {

    IPage<EnrtyCompetitionModel> selectPage(PageVo pageVo);


    EnrtyCompetitionModel detail(EnrtyCompetitionModel model);
}
