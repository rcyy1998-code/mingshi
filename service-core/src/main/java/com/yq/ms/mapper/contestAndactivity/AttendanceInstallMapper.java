package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.contestAndactivity.AttendanceInstall;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 签到设置 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface AttendanceInstallMapper extends BaseMapper<AttendanceInstall> {

    Page<AttendanceInstall> selpage(@Param("page") Page<AttendanceInstall> page,@Param("model") EventDynamicsModel model);
}
