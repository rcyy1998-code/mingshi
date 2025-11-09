package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Fraction;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 打分详情表（多次打分） Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface FractionMapper extends BaseMapper<Fraction> {

    IPage<Fraction> pages(@Param("page") IPage<Fraction> page,@Param("vo") EventDynamicsModel vo
            ,@Param("date") String date);

    AttendanceModel detail(@Param("id") Long id);

    IPage<AttendanceModel> pageToManage(@Param("page")IPage<AttendanceModel> page, @Param("model")EventDynamicsModel model);

    List<Judges> pagesList(@Param("id")Long id, @Param("date")String date);
}
