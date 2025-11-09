package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.ClaimRecordExcel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.service.contestAndactivity.ClaimRecordService;
import com.yq.ms.utils.ExcelUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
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
    @Resource
    ClaimRecordMapper claimRecordMapper;
    @Resource
    MeritMapper meritMapper;
    @Resource
    AttendanceMapper attendanceMapper;
    @Resource
    AttendanceInstallMapper attendanceInstallMapper;
    @Override
    public IPage<ClaimRecord> pages(EventDynamicsModel eventDynamicsModel) {
        IPage<ClaimRecord> page =new Page<>(eventDynamicsModel.getPage(),eventDynamicsModel.getSize());
        page = claimRecordMapper.pages(page,eventDynamicsModel);
        if (page.getRecords().size()>0){
            Merit merit = meritMapper.selectById(page.getRecords().get(0).getMeritId());
            AttendanceInstall install = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                    .eq("contest_extend_id", merit.getContestExtendId()));
            if (!Objects.isNull(install)) {
                for (ClaimRecord record : page.getRecords()) {
                    Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                            .eq("contest_extend_id", merit.getContestExtendId())
                            .eq("content_form_id",record.getContentFormId())
                    );
                    record.setAttendanceNum(attendance.getAttendanceNumber());
                }
            }
        }
        return page;
    }

    @Override
    public void excel(EventDynamicsModel eventDynamicsModel) {
        IPage<ClaimRecord> page =new Page<>(eventDynamicsModel.getPage(),eventDynamicsModel.getSize());
        page = claimRecordMapper.pages(page,eventDynamicsModel);
        if (!page.getRecords().isEmpty()){
            Merit merit = meritMapper.selectById(page.getRecords().get(0).getMeritId());
            AttendanceInstall install = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                    .eq("contest_extend_id", merit.getContestExtendId()));
            if (!Objects.isNull(install)) {
                for (ClaimRecord record : page.getRecords()) {
                    Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                            .eq("contest_extend_id", merit.getContestExtendId())
                            .eq("content_form_id",record.getContentFormId())
                    );
                    record.setAttendanceNum(attendance.getAttendanceNumber());
                }
            }
            ArrayList<ClaimRecordExcel> excels = new ArrayList<>();
            for (ClaimRecord record : page.getRecords()) {
                ClaimRecordExcel excel = new ClaimRecordExcel();
                excel.setContestName(record.getContestName());
                excel.setAttendanceNum(record.getAttendanceNum());
                excel.setPhone(record.getPhone());
                excel.setStuName(record.getStuName());
                if (record.getIsSceneEmail()==0){
                    excel.setIsSceneEmail("现场领取");
                    excel.setSceneAddress(record.getSceneAddress());
                }else {
                    excel.setIsSceneEmail("邮寄");
                    excel.setSceneAddress(record.getReceiveAddress());
                }
                excels.add(excel);
            }
            ExcelUtil.doWrite("邮寄表","",ClaimRecordExcel.class,excels);
        }

    }
}
