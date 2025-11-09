package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.AttendanceInstall;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 签到设置 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface AttendanceInstallService extends IService<AttendanceInstall> {

    Page<AttendanceInstall> selpage(EventDynamicsModel install);
}
