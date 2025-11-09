package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.FractionExcel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.mapper.contestAndactivity.ExaminationRoomMapper;
import com.yq.ms.mapper.contestAndactivity.FractionMapper;
import com.yq.ms.mapper.contestAndactivity.JudgesMapper;
import com.yq.ms.service.area.AreaAreaService;
import com.yq.ms.service.contestAndactivity.*;
import com.yq.ms.service.permission.UserService;
import com.yq.ms.service.student.StudentService;
import com.yq.ms.utils.BeanCopyUtil;
import com.yq.ms.utils.ExcelUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 打分详情表（多次打分） 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class FractionServiceImpl extends ServiceImpl<FractionMapper, Fraction> implements FractionService {
    @Resource
    FractionMapper fractionMapper;
    @Resource
    ExaminationRoomService examinationRoomService;
    @Resource
    JudgesMapper judgesMapper;
    @Resource
    ContestService contestService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    StudentService studentService;
    @Resource
    UserService userService;
    @Resource
    AreaAreaService areaAreaService;
    @Resource
    AreaContestPalaceService areaContestPalaceService;
    @Override
    public AttendanceModel detail(Long id) {
        AttendanceModel detail = fractionMapper.detail(id);
        ExaminationRoom examinationRoom = examinationRoomService.getById(detail.getRoomId());
        ArrayList<ActivityData> activityData = new ArrayList<>();
        if (!examinationRoom.getJudgeId().contains(",")){
            ActivityData data = new ActivityData();
            List<Fraction> fractions1 = fractionMapper.selectList(new QueryWrapper<Fraction>()
                    .eq("contest_extend_id", detail.getContestExtendId())
                            .eq("user_id",Long.parseLong(examinationRoom.getJudgeId()))
                    .eq("contest_form_id", detail.getContentFormId()).orderByAsc("times"));
            User userServiceById = userService.getById(Long.parseLong(examinationRoom.getJudgeId()));
            data.setName(userServiceById.getWechatName());
            data.setFractions(fractions1);
            activityData.add(data);
        }else {
            String[] split = examinationRoom.getJudgeId().split(",");
            for (String s : split) {
                ActivityData data = new ActivityData();
                List<Fraction> fractions1 = fractionMapper.selectList(new QueryWrapper<Fraction>()
                        .eq("contest_extend_id", detail.getContestExtendId())
                        .eq("user_id",Long.parseLong(s.trim()))
                        .eq("contest_form_id", detail.getContentFormId()).orderByAsc("times"));
                User userServiceById = userService.getById(Long.parseLong(s.trim()));
                data.setName(userServiceById.getWechatName());
                data.setFractions(fractions1);
                activityData.add(data);
            }

        }
        detail.setActivityData(activityData);
        StudentRegistration byId = studentRegistrationService.getById(detail.getContentFormId());
        Student byId1 = studentService.getById(byId.getStuId());
        AreaArea byId3 = areaAreaService.getById(byId1.getRegionId());
        AreaContestPalace byId2 = areaContestPalaceService.getById(byId.getZoneId());
        detail.setAreaName(byId3.getName());
        detail.setZoneName(byId2.getEntryAreaName());
        QueryWrapper<Fraction> wrapper = new QueryWrapper<>();
        wrapper.eq("contest_extend_id",detail.getContestExtendId());
        wrapper.eq("contest_form_id",detail.getContentFormId());
        BigDecimal sum;
        if (detail.getJudgeTypeId()==1){
            List<Fraction> fractions = fractionMapper.selectList(wrapper);
            sum = new BigDecimal(0);
            for (Fraction fraction : fractions) {
                BigDecimal bigDecimal =  fraction.getScore();
                if (Objects.isNull(bigDecimal))
                    bigDecimal = new BigDecimal(0);
                sum =  sum.add(bigDecimal);
            }
            BigDecimal decimal = sum.divide(new BigDecimal(fractions.size()),BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
            detail.setTotalScore(decimal);
        }
        else if (detail.getJudgeTypeId()==2){
            List<Fraction> fractions = fractionMapper.selectList(wrapper);
            sum = new BigDecimal(0);
            for (Fraction fraction : fractions) {
                BigDecimal bigDecimal =  fraction.getScore();
                if (Objects.isNull(bigDecimal))
                    bigDecimal = new BigDecimal(0);
                sum =  sum.add(bigDecimal);
            }
            detail.setTotalScore(sum);
        }
        else if(detail.getJudgeTypeId()==3){
            sum = new BigDecimal(0);
            Judges judges = judgesMapper.selectOne(new QueryWrapper<Judges>()
                    .eq("contest_extend_id", detail.getContestExtendId()));
            List<Fraction> fras;
            for (int i=1;i<judges.getScoringMethodTime()+1;i++){
                wrapper.eq("times",i);
                wrapper.orderByAsc("score");
                fras = fractionMapper.selectList(new QueryWrapper<Fraction>()
                        .eq("contest_extend_id",detail.getContestExtendId())
                        .eq("contest_form_id",detail.getContentFormId())
                        .eq("times", i).orderByAsc("score"));
//                    if (fractions.size()<3){
//                        for (Fraction fraction : fractions) {
//                            sum =  sum.add(fraction.getScore());
//                        }
//
//                    }else {
                for (int j=0;j<fras.size();j++) {
                    if (j==0||j==fras.size()-1)
                        continue;
                    BigDecimal bigDecimal =  fras.get(j).getScore();
                    if (Objects.isNull(bigDecimal))
                        bigDecimal = new BigDecimal(0);
                    sum =  sum.add(bigDecimal);
                }
//                    }
            }
            fras = fractionMapper.selectList(new QueryWrapper<Fraction>()
                    .eq("contest_extend_id",detail.getContestExtendId())
                    .eq("contest_form_id",detail.getContentFormId())
            );
            BigDecimal subtract = new BigDecimal(fras.size())
                    .subtract(new BigDecimal(2 * judges.getScoringMethodTime()));
            BigDecimal bigDecimal = sum.divide(subtract,BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
            detail.setTotalScore(bigDecimal);
        }else if (detail.getJudgeTypeId()==4){
            sum = new BigDecimal(0);
            Judges judges = judgesMapper.selectOne(new QueryWrapper<Judges>()
                    .eq("contest_extend_id", detail.getContestExtendId()));
            List<Fraction> fras;
            for (int i=1;i<judges.getScoringMethodTime()+1;i++) {
                wrapper.eq("times", i);
                wrapper.orderByAsc("score");
                fras = fractionMapper.selectList(new QueryWrapper<Fraction>()
                        .eq("contest_extend_id",detail.getContestExtendId())
                        .eq("contest_form_id",detail.getContentFormId())
                        .eq("times", i).orderByAsc("score")
                );
//                    if (fractions.size()<3){
//                        for (Fraction fraction : fractions) {
//                            sum =  sum.add(fraction.getScore());
//                        }
//
//                    }else {
                for (int j=0;j<fras.size();j++) {
                    if (j==0||j==fras.size()-1)
                        continue;
                    BigDecimal bigDecimal =  fras.get(j).getScore();
                    if (Objects.isNull(bigDecimal))
                        bigDecimal = new BigDecimal(0);
                    sum =  sum.add(bigDecimal);
                }
            }
            detail.setTotalScore(sum);
        }
        return detail;
    }

    @Override
    public IPage<AttendanceModel> pageToManage(EventDynamicsModel model) {
        IPage<AttendanceModel> page = new Page<>(model.getPage(), model.getSize());
        page = fractionMapper.pageToManage(page, model);
        if (page.getRecords().size() > 0){
            for (AttendanceModel record : page.getRecords()) {
                StudentRegistration byId = studentRegistrationService.getById(record.getContestFormId());
                Contest byId1 = contestService.getById(byId.getContestId());
                record.setContestName(byId1.getContestName());

                QueryWrapper<Fraction> wrapper = new QueryWrapper<>();
                wrapper.eq("contest_form_id", record.getContestFormId());
                wrapper.eq("contest_extend_id", record.getContestExtendId());
                wrapper.eq("registration_group_id", byId.getRegistrationGroupId());
                if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
                    wrapper.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());

                QueryWrapper judgesquery =  new QueryWrapper<Judges>();
                judgesquery.eq("contest_extend_id", record.getContestExtendId());
                judgesquery.eq("registration_group_id", byId.getRegistrationGroupId());
                if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
                    judgesquery.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());

                Judges judges = judgesMapper.selectOne(judgesquery);

                BigDecimal sum;
                if (record.getJudgeTypeId() == 1){
                    List<Fraction> fractions = fractionMapper.selectList(wrapper);
                    sum = new BigDecimal(0);
                    for (Fraction fraction : fractions) {
                        BigDecimal bigDecimal =  fraction.getScore();
                        if (Objects.isNull(bigDecimal))
                            bigDecimal = new BigDecimal(0);
                        sum =  sum.add(bigDecimal);
                    }
                    BigDecimal decimal = sum.divide(new BigDecimal(fractions.size()),RoundingMode.CEILING).setScale(2, RoundingMode.HALF_UP);
                    record.setTotalScore(decimal);
                }
                else if (record.getJudgeTypeId() == 2){
                    List<Fraction> fractions = fractionMapper.selectList(wrapper);
                    sum = new BigDecimal(0);
                    for (Fraction fraction : fractions) {
                        BigDecimal bigDecimal =  fraction.getScore();
                        if (Objects.isNull(bigDecimal))
                            bigDecimal = new BigDecimal(0);
                        sum =  sum.add(bigDecimal);
                    }
                    record.setTotalScore(sum);
                }
                else if(record.getJudgeTypeId() == 3){
                    sum = new BigDecimal(0);
                    List<Fraction> fras;
                    fras = fractionMapper.selectList(wrapper);
                    Map<Long, List<Fraction>> groupedStudents = groupByClassName(fras);
                    for (Map.Entry<Long, List<Fraction>> entry : groupedStudents.entrySet()) {
                        List<Fraction> collect = entry.getValue().stream().sorted(Comparator.comparing(Fraction::getScore)).collect(Collectors.toList());
                        for (Fraction fraction : collect) {
                            sum =  sum.add(fraction.getScore());
                        }
                        sum =  sum.subtract(collect.get(0).getScore());
                        sum =  sum.subtract(collect.get(collect.size()-1).getScore());
                    }
                    BigDecimal divide = new BigDecimal(fras.size()).divide(new BigDecimal(judges.getScoringMethodTime()), BigDecimal.ROUND_CEILING);
                    BigDecimal multiply = new BigDecimal(2).multiply(divide);
                    BigDecimal subtract = new BigDecimal(fras.size())
                            .subtract(multiply);
                    BigDecimal bigDecimal = sum.divide(subtract,BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
                    record.setTotalScore(bigDecimal);
//
//                for (int i=1;i<judges.getScoringMethodTime()+1;i++){
//                    wrapper.eq("times",i);
//                    wrapper.orderByAsc("score");
//                    fras = fractionService.list(wrapper);
////                    if (fractions.size()<3){
////                        for (Fraction fraction : fractions) {
////                            sum =  sum.add(fraction.getScore());
////                        }
////
////                    }else {
//                    for (int j=0;j<fras.size();j++) {
//                        if (j==0||j==fras.size()-1)
//                            continue;
//                        BigDecimal bigDecimal =  fras.get(j).getScore();
////                        if (Objects.isNull(bigDecimal))
////                            bigDecimal = new BigDecimal(0);
//                        sum =  sum.add(bigDecimal);
//                    }
////                    }
//                }
//
//                QueryWrapper fraquery1 =  new QueryWrapper<Fraction>();
//                fraquery1.eq("contest_form_id", byId.getContestFormId());
//                fraquery1.eq("contest_extend_id", byId.getContestExtendId());
//                fraquery1.eq("registration_group_id", byId.getRegistrationGroupId());
//                if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
//                    fraquery1.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());
//
//                fras = fractionService.list(fraquery1);
//                BigDecimal subtract = new BigDecimal(fras.size())
//                        .subtract(new BigDecimal(2 * judges.getScoringMethodTime()));
//                BigDecimal bigDecimal = sum.divide(subtract,BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
//                one.setTotalScore(bigDecimal);
                }else if (record.getJudgeTypeId() == 4){
                    sum = new BigDecimal(0);
                    List<Fraction> fras;

                    fras = fractionMapper.selectList(wrapper);
                    Map<Long, List<Fraction>> groupedStudents = groupByClassName(fras);
                    for (Map.Entry<Long, List<Fraction>> entry : groupedStudents.entrySet()) {
                        List<Fraction> collect = entry.getValue().stream().sorted(Comparator.comparing(Fraction::getScore)).collect(Collectors.toList());
                        for (Fraction fraction : collect) {
                            sum =  sum.add(fraction.getScore());
                        }
                        sum =  sum.subtract(collect.get(0).getScore());
                        sum =  sum.subtract(collect.get(collect.size()-1).getScore());
                    }
                    record.setTotalScore(sum);

//                for (int i=1;i<judges.getScoringMethodTime()+1;i++) {
//                    wrapper.eq("times", i);
//                    wrapper.orderByAsc("score");
//                    fras = fractionService.list(wrapper);
////                    if (fractions.size()<3){
////                        for (Fraction fraction : fractions) {
////                            sum =  sum.add(fraction.getScore());
////                        }
////
////                    }else {
//                    for (int j=0;j<fras.size();j++) {
//                        if (j==0||j==fras.size()-1)
//                            continue;
//                        BigDecimal bigDecimal =  fras.get(j).getScore();
////                        if (Objects.isNull(bigDecimal))
////                            bigDecimal = new BigDecimal(0);
//                        sum =  sum.add(bigDecimal);
//                    }
//                }
//                one.setTotalScore(sum);
                }

//
//                BigDecimal sum;
//                if (record.getJudgeTypeId() == 1) {
//                    List<Fraction> fractions = fractionMapper.selectList(wrapper);
//                    sum = new BigDecimal(0);
//                    for (Fraction fraction : fractions) {
//                        BigDecimal bigDecimal = fraction.getScore();
//                        if (Objects.isNull(bigDecimal))
//                            bigDecimal = new BigDecimal(0);
//                        sum = sum.add(bigDecimal);
//                    }
//                    BigDecimal decimal = sum.divide(new BigDecimal(fractions.size()), BigDecimal.ROUND_CEILING)
//                            .setScale(2, RoundingMode.HALF_UP);
//                    record.setTotalScore(decimal);
//                } else if (record.getJudgeTypeId() == 2) {
//                    List<Fraction> fractions = fractionMapper.selectList(wrapper);
//                    sum = new BigDecimal(0);
//                    for (Fraction fraction : fractions) {
//                        BigDecimal bigDecimal = fraction.getScore();
//                        if (Objects.isNull(bigDecimal))
//                            bigDecimal = new BigDecimal(0);
//                        sum = sum.add(bigDecimal);
//                    }
//                    record.setTotalScore(sum);
//                } else if (record.getJudgeTypeId() == 3) {
//                    sum = new BigDecimal(0);
//                    Judges judges = judgesMapper.selectOne(new QueryWrapper<Judges>()
//                            .eq("contest_extend_id", record.getContestExtendId()));
//                    List<Fraction> fra;
//                    for (int i = 1; i < judges.getScoringMethodTime() + 1; i++) {
//                        wrapper.eq("times", i);
//                        wrapper.orderByAsc("score");
//                        fra = fractionMapper.selectList(new QueryWrapper<Fraction>()
//                                .eq("contest_extend_id", record.getContestExtendId())
//                                .eq("contest_form_id", record.getContentFormId())
//                                .eq("times", i).orderByAsc("score"));
////                    if (fractions.size()<3){
////                        for (Fraction fraction : fractions) {
////                            sum =  sum.add(fraction.getScore());
////                        }
////
////                    }else {
//                        for (int j = 0; j < fra.size(); j++) {
//                            if (j == 0 || j == fra.size() - 1)
//                                continue;
//                            BigDecimal bigDecimal = fra.get(j).getScore();
//                            if (Objects.isNull(bigDecimal))
//                                bigDecimal = new BigDecimal(0);
//                            sum = sum.add(bigDecimal);
//                        }
////                    }
//                    }
//                    fra = fractionMapper.selectList(new QueryWrapper<Fraction>()
//                            .eq("contest_extend_id", record.getContestExtendId())
//                            .eq("contest_form_id", record.getContentFormId())
//                    );
//                    BigDecimal subtract = new BigDecimal(fra.size())
//                            .subtract(new BigDecimal(2 * judges.getScoringMethodTime()));
//                    BigDecimal bigDecimal = sum.divide(subtract, BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
//                    record.setTotalScore(bigDecimal);
//                } else if (record.getJudgeTypeId() == 4) {
//                    sum = new BigDecimal(0);
//                    Judges judges = judgesMapper.selectOne(new QueryWrapper<Judges>()
//                            .eq("contest_extend_id", record.getContestExtendId()));
//                    List<Fraction> fra;
//                    for (int i = 1; i < judges.getScoringMethodTime() + 1; i++) {
//                        wrapper.eq("times", i);
//                        wrapper.orderByAsc("score");
//                        fra = fractionMapper.selectList(new QueryWrapper<Fraction>()
//                                .eq("contest_extend_id", record.getContestExtendId())
//                                .eq("contest_form_id", record.getContentFormId())
//                                .eq("times", i).orderByAsc("score")
//                        );
////                    if (fractions.size()<3){
////                        for (Fraction fraction : fractions) {
////                            sum =  sum.add(fraction.getScore());
////                        }
////
////                    }else {
//                        for (int j = 0; j < fra.size(); j++) {
//                            if (j == 0 || j == fra.size() - 1)
//                                continue;
//                            BigDecimal bigDecimal = fra.get(j).getScore();
//                            if (Objects.isNull(bigDecimal))
//                                bigDecimal = new BigDecimal(0);
//                            sum = sum.add(bigDecimal);
//                        }
//                    }
//                    record.setTotalScore(sum);
//                }
            }
    }
        return page;
    }

    @Override
    public void excel(EventDynamicsModel model) {
        IPage<AttendanceModel> page = new Page<>(model.getPage(), model.getSize());
        page = fractionMapper.pageToManage(page, model);
        if (page.getRecords().size() > 0){
            for (AttendanceModel record : page.getRecords()) {
                StudentRegistration byId = studentRegistrationService.getById(record.getContestFormId());
                Contest byId1 = contestService.getById(byId.getContestId());
                record.setContestName(byId1.getContestName());

                QueryWrapper<Fraction> wrapper = new QueryWrapper<>();
                wrapper.eq("contest_form_id", record.getContestFormId());
                wrapper.eq("contest_extend_id", record.getContestExtendId());
                wrapper.eq("registration_group_id", byId.getRegistrationGroupId());
                if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
                    wrapper.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());

                QueryWrapper judgesquery =  new QueryWrapper<Judges>();
                judgesquery.eq("contest_extend_id", record.getContestExtendId());
                judgesquery.eq("registration_group_id", byId.getRegistrationGroupId());
                if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
                    judgesquery.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());

                Judges judges = judgesMapper.selectOne(judgesquery);

                BigDecimal sum;
                if (record.getJudgeTypeId() == 1){
                    List<Fraction> fractions = fractionMapper.selectList(wrapper);
                    sum = new BigDecimal(0);
                    for (Fraction fraction : fractions) {
                        BigDecimal bigDecimal =  fraction.getScore();
                        if (Objects.isNull(bigDecimal))
                            bigDecimal = new BigDecimal(0);
                        sum =  sum.add(bigDecimal);
                    }
                    BigDecimal decimal = sum.divide(new BigDecimal(fractions.size()),RoundingMode.CEILING).setScale(2, RoundingMode.HALF_UP);
                    record.setTotalScore(decimal);
                }
                else if (record.getJudgeTypeId() == 2){
                    List<Fraction> fractions = fractionMapper.selectList(wrapper);
                    sum = new BigDecimal(0);
                    for (Fraction fraction : fractions) {
                        BigDecimal bigDecimal =  fraction.getScore();
                        if (Objects.isNull(bigDecimal))
                            bigDecimal = new BigDecimal(0);
                        sum =  sum.add(bigDecimal);
                    }
                    record.setTotalScore(sum);
                }
                else if(record.getJudgeTypeId() == 3){
                    sum = new BigDecimal(0);
                    List<Fraction> fras;
                    fras = fractionMapper.selectList(wrapper);
                    Map<Long, List<Fraction>> groupedStudents = groupByClassName(fras);
                    for (Map.Entry<Long, List<Fraction>> entry : groupedStudents.entrySet()) {
                        List<Fraction> collect = entry.getValue().stream().sorted(Comparator.comparing(Fraction::getScore)).collect(Collectors.toList());
                        for (Fraction fraction : collect) {
                            sum =  sum.add(fraction.getScore());
                        }
                        sum =  sum.subtract(collect.get(0).getScore());
                        sum =  sum.subtract(collect.get(collect.size()-1).getScore());
                    }
                    BigDecimal divide = new BigDecimal(fras.size()).divide(new BigDecimal(judges.getScoringMethodTime()), BigDecimal.ROUND_CEILING);
                    BigDecimal multiply = new BigDecimal(2).multiply(divide);
                    BigDecimal subtract = new BigDecimal(fras.size())
                            .subtract(multiply);
                    BigDecimal bigDecimal = sum.divide(subtract,BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
                    record.setTotalScore(bigDecimal);
                }else if (record.getJudgeTypeId() == 4){
                    sum = new BigDecimal(0);
                    List<Fraction> fras;

                    fras = fractionMapper.selectList(wrapper);
                    Map<Long, List<Fraction>> groupedStudents = groupByClassName(fras);
                    for (Map.Entry<Long, List<Fraction>> entry : groupedStudents.entrySet()) {
                        List<Fraction> collect = entry.getValue().stream().sorted(Comparator.comparing(Fraction::getScore)).collect(Collectors.toList());
                        for (Fraction fraction : collect) {
                            sum =  sum.add(fraction.getScore());
                        }
                        sum =  sum.subtract(collect.get(0).getScore());
                        sum =  sum.subtract(collect.get(collect.size()-1).getScore());
                    }
                    record.setTotalScore(sum);
                }

            }
        }

        if (!page.getRecords().isEmpty()){
            List<FractionExcel> fractionExcels = BeanCopyUtil.copyList(page.getRecords(), FractionExcel.class);
            ExcelUtil.doWrite("打分表","",FractionExcel.class,fractionExcels);
        }
    }


    public Map<Long, List<Fraction>> groupByClassName(List<Fraction> students) {
        return students.stream()
                .collect(Collectors.groupingBy(Fraction::getUserId));
    }
}
