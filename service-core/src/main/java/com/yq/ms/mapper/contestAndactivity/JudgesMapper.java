package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * 评委打分创建表 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface JudgesMapper extends BaseMapper<Judges> {

    IPage<Judges> pageCup(@Param("page") IPage<Judges> page,@Param("model") EventDynamicsModel model);

    Page<Judges> selpage(@Param("page")IPage<Judges> page, @Param("model")EventDynamicsModel model);
}
