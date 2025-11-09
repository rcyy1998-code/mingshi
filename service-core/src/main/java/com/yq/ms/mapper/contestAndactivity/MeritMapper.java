package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.Merit;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * 奖状创建表 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface MeritMapper extends BaseMapper<Merit> {

    IPage<Merit> pageToMerit(@Param("page") IPage<Merit> page,@Param("model") EventDynamicsModel model);
}
