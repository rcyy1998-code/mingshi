package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * 赛事结果表 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-15
 */
public interface ContestResultMapper extends BaseMapper<ContestResult> {

    IPage<AttendanceModel> pageToResult(@Param("page") IPage<AttendanceModel> page,@Param("model") EventDynamicsModel model);
}
