package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.AttendanceInstall;
import com.yq.ms.entity.contestAndactivity.ClaimRecord;
import com.yq.ms.entity.contestAndactivity.Merit;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.AttendanceInstallMapper;
import com.yq.ms.mapper.contestAndactivity.AttendanceMapper;
import com.yq.ms.mapper.contestAndactivity.ClaimRecordMapper;
import com.yq.ms.mapper.contestAndactivity.MeritMapper;
import com.yq.ms.service.contestAndactivity.ClaimRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * <p>
 * 领取记录 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class ClaimRecordServiceImpl extends ServiceImpl<ClaimRecordMapper, ClaimRecord> implements ClaimRecordService {

}
