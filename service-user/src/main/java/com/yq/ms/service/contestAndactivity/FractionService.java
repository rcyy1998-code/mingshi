package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.Fraction;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 打分详情表（多次打分） 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface FractionService extends IService<Fraction> {

    Map pages(EventDynamicsModel vo);

    List<Judges> pagesList();
}
