package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.ClaimRecord;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * 领取记录 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface ClaimRecordMapper extends BaseMapper<ClaimRecord> {
    IPage<ClaimRecord> pages(@Param("page") IPage<ClaimRecord> page, @Param("model")EventDynamicsModel model);
}
