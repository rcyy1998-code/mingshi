package com.yq.ms.service.contestAndactivity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.ContestResultExcel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.service.contestAndactivity.AttendanceInstallService;
import com.yq.ms.service.contestAndactivity.ContestResultService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.ExcelUtil;
import org.apache.poi.ss.formula.ptg.LessEqualPtg;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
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
    @Resource
    ContestResultMapper contestResultMapper;
    @Resource
    AttendanceInstallMapper attendanceInstallMapper;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Override
    public IPage<AttendanceModel> pageToResult(EventDynamicsModel model) {
        IPage<AttendanceModel> page = new Page<>(model.getPage(),model.getSize());
        model.setContestExtendId(model.getId());
        AttendanceInstall attendanceInstall = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                .eq("contest_extend_id", model.getContestExtendId()));
        if (Objects.isNull(attendanceInstall)) {
            model.setType(1);
            page = contestResultMapper.pageToResult(page, model);
        }else {
            model.setType(2);
            page = contestResultMapper.pageToResult(page, model);
            RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectById(model.getContestExtendId());
            //比例晋级
            if (point.getIsPercentageType()==0) {
                //晋级人数
                int round = (int) Math.round(page.getRecords().size() * point.getPercentageNum() * 0.01);
                for (int i= 0;i<round;i++){
                    if (!Objects.isNull(page.getRecords().get(i).getState())&&page.getRecords().get(i).getState() == 1){
                    }else
                    page.getRecords().get(i).setState(3);
                }
                if (round>1) {
                    for (int j = round; j < page.getRecords().size(); j++) {
                        if (page.getRecords().get(round - 1).getTotalScore() == page.getRecords().get(j).getTotalScore() &&
                                page.getRecords().get(j).getState() == 1) {
                        } else if (page.getRecords().get(round - 1).getTotalScore() == page.getRecords().get(j).getTotalScore() &&
                                page.getRecords().get(j).getState() != 1)
                            page.getRecords().get(j).setState(3);
                    }
                }
            }
            //人数晋级
            else {
                if (point.getPercentageNum()>=page.getRecords().size()){
                for (AttendanceModel record : page.getRecords()) {
                    record.setProposed(1L);
                    if (record.getState() == 1){
                    }else
                        record.setState(3);
                    if (!Objects.isNull(record.getState())&&record.getState() == 1){
                    }else
                        record.setState(3);
                }


                }else {
                    for (int i= 0;i<point.getPercentageNum();i++){
                        page.getRecords().get(i).setProposed(1L);
                        if (page.getRecords().get(i).getState() == 1){
                        }else
                            page.getRecords().get(i).setState(3);

                        if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(i).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(i).getState())&&    page.getRecords().get(i).getState() == 1){
                        }else if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(i).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(i).getState())&&  page.getRecords().get(i).getState() != 1)
                            page.getRecords().get(i).setState(3);
                    }
                    for (int j=point.getPercentageNum();j<page.getRecords().size();j++){
                        if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(j).getTotalScore())
                            page.getRecords().get(j).setProposed(1L);
                        else
                            page.getRecords().get(j).setProposed(2L);

                        if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(j).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(j).getState())&& page.getRecords().get(j).getState() == 1){
                        }else if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(j).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(j).getState())&& page.getRecords().get(j).getState() != 1)
                            page.getRecords().get(j).setState(3);
                    }
                }
            }
        }
        return page;
    }

    @Override
    public void excel(EventDynamicsModel model) {
        IPage<AttendanceModel> page = new Page<>(model.getPage(),model.getSize());
        model.setContestExtendId(model.getId());
        AttendanceInstall attendanceInstall = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                .eq("contest_extend_id", model.getContestExtendId()));
        if (Objects.isNull(attendanceInstall)) {
            model.setType(1);
            page = contestResultMapper.pageToResult(page, model);
        }else {
            model.setType(2);
            page = contestResultMapper.pageToResult(page, model);
            RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectById(model.getContestExtendId());
            //比例晋级
            if (point.getIsPercentageType()==0) {
                //晋级人数
                int round = (int) Math.round(page.getRecords().size() * point.getPercentageNum() * 0.01);
                for (int i= 0;i<round;i++){
                    if (!Objects.isNull(page.getRecords().get(i).getState())&&page.getRecords().get(i).getState() == 1){
                    }else
                        page.getRecords().get(i).setState(3);
                }
                if (round>1) {
                    for (int j = round; j < page.getRecords().size(); j++) {
                        if (page.getRecords().get(round - 1).getTotalScore() == page.getRecords().get(j).getTotalScore() &&
                                page.getRecords().get(j).getState() == 1) {
                        } else if (page.getRecords().get(round - 1).getTotalScore() == page.getRecords().get(j).getTotalScore() &&
                                page.getRecords().get(j).getState() != 1)
                            page.getRecords().get(j).setState(3);
                    }
                }
            }
            //人数晋级
            else {
                if (point.getPercentageNum()>=page.getRecords().size()){
                    for (AttendanceModel record : page.getRecords()) {
                        record.setProposed(1L);
                        if (record.getState() == 1){
                        }else
                            record.setState(3);
                        if (!Objects.isNull(record.getState())&&record.getState() == 1){
                        }else
                            record.setState(3);
                    }


                }else {
                    for (int i= 0;i<point.getPercentageNum();i++){
                        page.getRecords().get(i).setProposed(1L);
                        if (page.getRecords().get(i).getState() == 1){
                        }else
                            page.getRecords().get(i).setState(3);

                        if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(i).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(i).getState())&&    page.getRecords().get(i).getState() == 1){
                        }else if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(i).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(i).getState())&&  page.getRecords().get(i).getState() != 1)
                            page.getRecords().get(i).setState(3);
                    }
                    for (int j=point.getPercentageNum();j<page.getRecords().size();j++){
                        if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(j).getTotalScore())
                            page.getRecords().get(j).setProposed(1L);
                        else
                            page.getRecords().get(j).setProposed(2L);

                        if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(j).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(j).getState())&& page.getRecords().get(j).getState() == 1){
                        }else if (page.getRecords().get(point.getPercentageNum()-1).getTotalScore()==page.getRecords().get(j).getTotalScore()&&
                                !Objects.isNull(page.getRecords().get(j).getState())&& page.getRecords().get(j).getState() != 1)
                            page.getRecords().get(j).setState(3);
                    }
                }
            }
        }
        if (!page.getRecords().isEmpty()){
            ArrayList<ContestResultExcel> excels = new ArrayList<>();
            for (AttendanceModel record : page.getRecords()) {
                ContestResultExcel excel = new ContestResultExcel();
                excel.setStuName(record.getStuName());
                excel.setPhone(record.getPhone());
                excel.setRegistrationGroupName(record.getRegistrationGroupName());
                excel.setRegistrationGroupTypeName(record.getRegistrationGroupTypeName());
                if (!Objects.isNull(record.getTotalScore()))
                    excel.setTotalScore(record.getTotalScore().toString());
                if (!Objects.isNull(record.getAttendanceTime()))
                excel.setAttendanceTime(DateTimeUtil.getStrDateTime(record.getAttendanceTime()));
                if (record.getState()==0)
                    excel.setState("待晋级");
                if (record.getState()==1)
                    excel.setState("晋级");
                if (record.getState()==3)
                    excel.setState("淘汰");
                if (record.getIsBatch()==0)
                    excel.setIsBatch("否");
                else
                    excel.setIsBatch("是");
                if (record.getEntryType()==1)
                    excel.setEntryType("个人");
                else
                    excel.setEntryType("团队");

                excels.add(excel);
            }
            ExcelUtil.doWrite("赛事结果","",ContestResultExcel.class,excels);

        }


    }

}
