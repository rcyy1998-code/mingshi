package com.yq.ms.service.contestAndactivity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 赛事结果表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-15
 */
public interface ContestResultService extends IService<ContestResult> {

    IPage<AttendanceModel> pageToResult(EventDynamicsModel model);

    void excel(EventDynamicsModel model);
}
