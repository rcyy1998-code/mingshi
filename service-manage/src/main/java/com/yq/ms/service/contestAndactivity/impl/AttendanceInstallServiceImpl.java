package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.AttendanceInstall;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.AttendanceInstallMapper;
import com.yq.ms.service.contestAndactivity.AttendanceInstallService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 签到设置 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class AttendanceInstallServiceImpl extends ServiceImpl<AttendanceInstallMapper, AttendanceInstall> implements AttendanceInstallService {
    @Resource
    AttendanceInstallMapper attendanceInstallMapper;
    @Override
    public Page<AttendanceInstall> selpage(EventDynamicsModel install) {
        Page<AttendanceInstall> page = new Page<>(install.getPage(), install.getSize());
        page = attendanceInstallMapper.selpage(page,install);
        return page;
    }
}
