package com.yq.ms.service.contestAndactivity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.AttendanceInstall;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.AttendanceInstallMapper;
import com.yq.ms.mapper.contestAndactivity.ContestResultMapper;
import com.yq.ms.mapper.contestAndactivity.RegistrationCompetitionPointMapper;
import com.yq.ms.service.contestAndactivity.ContestResultService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * <p>
 * 赛事结果表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-15
 */
@Service
public class ContestResultServiceImpl extends ServiceImpl<ContestResultMapper, ContestResult> implements ContestResultService {

}
