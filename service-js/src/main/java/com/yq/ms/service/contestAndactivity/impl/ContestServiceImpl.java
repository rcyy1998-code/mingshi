package com.yq.ms.service.contestAndactivity.impl;


import cn.hutool.core.util.IdcardUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.area.AreaCity;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.area.AreaCityMapper;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 赛事表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class ContestServiceImpl extends ServiceImpl<ContestMapper, Contest> implements ContestService {
    @Resource
    ContestMapper contestMapper;
    @Resource
    AreaContestPalaceMapper areaContestPalaceMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    GroupCategoryMapper groupCategoryMapper;
    @Resource
    AreaAreaMapper areaAreaMapper;
    @Resource
    AreaCityMapper areaCityMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;


    @Resource
    EnrtyCompetitionModelMapper enrtyCompetitionModelMapper;

    @Resource
    StudentMapper studentMapper;

    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    UserCollectMapper userCollectMapper;
    @Resource
    ContestFormTeamMapper contestFormTeamMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Resource
    AttendanceInstallMapper attendanceInstallMapper;
    @Resource
    AttendanceMapper attendanceMapper;
    @Resource
    MeritMapper meritMapper;
    @Resource
    ClaimRecordMapper claimRecordMapper;
    @Override
    public List<MyContestModel> xgscontest(EventDynamicsModel eventDynamicsModel) {
        User user = UserThreadLocal.get();
        TeacherInformation phone = teacherInformationMapper.selectOne(new QueryWrapper<TeacherInformation>()
                .eq("phone", user.getPhone()).eq("type",1));
        eventDynamicsModel.setTeacherId(phone.getId());
        eventDynamicsModel.setNowDate(DateTimeUtil.getStrDateTime3(new Date()));
        List<MyContestModel> models =  contestMapper.xgscontest(eventDynamicsModel);
        if (models.size()>0){
            for (MyContestModel model : models) {
                long beginDevelopTime = Long.parseLong(DateTimeUtil.getStrDateTime3(model.getBeginDevelopTime()).replace("-", ""));
                long over = Long.parseLong(DateTimeUtil.getStrDateTime3(model.getOverDevelopTime()).replace("-", ""));
                long now = Long.parseLong(DateTimeUtil.getStrDateTime3(new Date()).replace("-", ""));
                if (beginDevelopTime<=now&&over>=now)
                    model.setBeginOrOver(0);
                else
                    model.setBeginOrOver(1);
            }

        }
        return models;
    }


    @Override
    public  Contest  cupDetail(Long id) {
        User user = UserThreadLocal.get();
        Contest contest = contestMapper.selectById(id);
        //todo 报名人数等报名搞完
        UserCollect userCollect = userCollectMapper.selectOne(new QueryWrapper<UserCollect>()
                .eq("other_id", contest.getId()).eq("user_id", user.getId()));
        if (Objects.isNull(userCollect))
            contest.setIsSC(0);
        else
            contest.setIsSC(1);
        return contest;
    }

    @Override
    public  ContestModel  cupDetails(Long id) {
        ContestModel contestModel = new ContestModel();
        Contest contest = contestMapper.selectById(id);
        contestModel.setContest(contest);
        Organization organization = organizationMapper.selectById(contest.getCreateUserId());
        contest.setOrganName(organization.getName());

        EnrtyCompetitionModel model = enrtyCompetitionModelMapper.selectById(contest.getContestEnrollId());
        String sss = "["+model.getForm()+"]";
        String formZi = "["+model.getFormZi()+"]";
        //List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
        List<SysDic> sysDics = JSONObject.parseArray(sss,SysDic.class);
//            JSONArray jsonArray = JSONObject.parseArray(sss);
        List<SysDicData> sysDicDataList =JSONObject.parseArray(formZi,SysDicData.class);
        //List<SysDicData> sysDicDataList =  (List<SysDicData>)JSONArray.parse(formZi);
        if (sysDicDataList.size()>0){
            for (SysDic sysDic : sysDics) {
                ArrayList<SysDicData> sysDicData1 = new ArrayList<>();
                for (SysDicData sysDicData : sysDicDataList) {
                    if (sysDicData.getDicId().equals(sysDic.getId()))
                        sysDicData1.add(sysDicData);
                }
                sysDic.setChildren(sysDicData1);
            }
        }
        contestModel.setSysDics(sysDics);

//        String sss = "["+model.getForm()+"]";
//        List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
//        List<SysDic> collect = sysDics.stream().sorted(Comparator.comparing(e -> e.getModelSort())).collect(Collectors.toList());
//        //List<SysDic> sysDics =  JSONObject.parseArray(model.getForm(),SysDic.class);
//        contestModel.setSysDics(collect);
        List<AreaContestPalace> contestPalaces = areaContestPalaceMapper.selectList(new QueryWrapper<AreaContestPalace>()
                .eq("zone_id", id));
        if (contestPalaces.size()>0){
            for (AreaContestPalace contestPalace : contestPalaces) {
                ArrayList<AreaArea> areaAreas = new ArrayList<>();
                if (!Objects.isNull(contestPalace.getPalaceId())){
                    for (String s : contestPalace.getPalaceId().split(",")) {
                        Organization organization1 = organizationMapper.selectById(Long.valueOf(s.trim()));
                        AreaArea areaArea = new AreaArea();
                        areaArea.setId(organization1.getId());
                        areaArea.setName(organization1.getName());
                        areaAreas.add(areaArea);
                    }

                }else {
                    for (String s : contestPalace.getAreaId().split(",")) {
                        AreaArea areaArea = areaAreaMapper.selectById(Long.valueOf(s.trim()));
                        areaAreas.add(areaArea);
                    }
                }
                contestPalace.setAreaAreas(areaAreas);
            }
            contestModel.setAreas(contestPalaces);
        }

        List<RegistrationGroup> registrationGroups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", id));
        contestModel.setRegistrationGroups(registrationGroups);

        List<RegistrationCompetitionPoint> registrationCompetitionPoints = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>().eq("contest_id", id));
        contestModel.setRegistrationCompetitionPoints(registrationCompetitionPoints);

        return contestModel;
    }

    @Override
    public  List<MyContestModel> myPage(EventDynamicsModel model) {
        IPage<MyContestModel> page = new Page<>(model.getPage(), model.getSize());
        User user = UserThreadLocal.get();
        model.setCreateUserId(user.getId());
        String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd");
        model.setNowDate(format);
        //page =  contestMapper.myPage(page,model);
        List<MyContestModel> models=  contestMapper.myPage(model);
        List<MyContestModel> models1 = contestMapper.myPageToOne(model);
        if (models1.size()>0) {
            for (MyContestModel myContestModel : models1) {
                models.add(myContestModel);
            }
            Collections.sort(models, new Comparator<MyContestModel>() {
                @Override
                public int compare(MyContestModel o1, MyContestModel o2) {
                    return Long.compare(o2.getStudentCreateTime().getTime(),o1.getStudentCreateTime().getTime());
                }
            });
        }
        if (!Objects.isNull(model.getType())&&models.size()>0){
            for (MyContestModel record : models) {
                RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectById(record.getPointId());
                RegistrationCompetitionPoint point1 = registrationCompetitionPointMapper.selectOne(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", point.getContestId())
                        .eq("enable", 1));
                List<RegistrationCompetitionPoint> point2 = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", point.getContestId())
                        .orderByAsc("create_time"));
                if (point2.get(0).getId().equals(point1.getId()))
                    record.setIsOne(1);
                else
                    record.setIsOne(0);

                if (point1.getId().equals(point.getId())||point1.getCreateTime().after(point.getCreateTime()))
                    record.setBlockbutton(1);
                else
                    record.setBlockbutton(0);
                Merit merit = meritMapper.selectOne(new QueryWrapper<Merit>()
                        .eq("contest_extend_id", record.getPointId()));
                if (!Objects.isNull(merit)){
                    record.setMeritId(merit.getId());
                    ClaimRecord contest_form_id = claimRecordMapper.selectOne(new QueryWrapper<ClaimRecord>()
                            .eq("content_form_id", record.getContestFormId()));
                    if (Objects.isNull(contest_form_id))
                        record.setClaimRecordId(0);
                    else
                        record.setClaimRecordId(1);
                }
                AttendanceInstall attendanceInstall = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_extend_id", record.getPointId()));
                if (Objects.isNull(attendanceInstall))
                    record.setIsAttendance(2);
                else {
                    Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                            .eq("content_form_id", record.getContestFormId())
                            .eq("contest_extend_id", record.getPointId()));
                    if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==0)
                        record.setIsAttendance(0);
                    else if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==1){
                        record.setIsAttendance(1);
                        record.setCodeNum(attendance.getAttendanceNumber());
                    }
                }

                record.setType(model.getType());
                if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==3){
                    record.setType(4);
                    continue;
                }else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==5){
                    record.setType(4);
                    continue;
                }
                long now = Long.parseLong(DateTimeUtil.getStrDateTime3(new Date())
                        .replaceAll("-", ""));
                Long beginApplicationTime = null;
                if (!Objects.isNull(record.getBeginApplicationTime()))
                    beginApplicationTime = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getBeginApplicationTime())
                            .replaceAll("-", ""));
                Long overApplicationTime = null;
                if (!Objects.isNull(record.getOverApplicationTime()))
                    overApplicationTime = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getOverApplicationTime())
                            .replaceAll("-", ""));
                List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", record.getId()).orderByAsc("create_time"));

//                if (points.get(0).getId().equals(record.getPointId())
//                        &&!Objects.isNull(beginApplicationTime)&&!Objects.isNull(overApplicationTime)
//                        &&beginApplicationTime<=now&&overApplicationTime>=now){
//                    record.setType(0);
//                    continue;
//                }
            }
        }else if (Objects.isNull(model.getType())&&models.size()>0){
            for (MyContestModel record : models) {
                RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectById(record.getPointId());
                RegistrationCompetitionPoint point1 = registrationCompetitionPointMapper.selectOne(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", point.getContestId())
                        .eq("enable", 1));
                List<RegistrationCompetitionPoint> point2 = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", point.getContestId())
                        .orderByAsc("create_time"));
                if (point2.get(0).getId().equals(point1.getId()))
                    record.setIsOne(1);
                else
                    record.setIsOne(0);

                int j = 0;
                int k = 0;
                for (int i = 0;i<point2.size();i++){
                    if (point2.get(i).getId().equals(point1.getId())){
                        j = i;
                        continue;
                    }
                    if (point2.get(i).getId().equals(point.getId())){
                        k = i;
                        continue;
                    }
                }
                if (point1.getId().equals(point.getId())||j>=k)
                    record.setBlockbutton(1);
                else
                    record.setBlockbutton(0);
                Merit merit = meritMapper.selectOne(new QueryWrapper<Merit>()
                        .eq("contest_extend_id", record.getPointId()));
                if (!Objects.isNull(merit)){
                    record.setMeritId(merit.getId());
                    ClaimRecord contest_form_id = claimRecordMapper.selectOne(new QueryWrapper<ClaimRecord>()
                            .eq("content_form_id", record.getContestFormId()));
                    if (Objects.isNull(contest_form_id))
                        record.setClaimRecordId(0);
                    else
                        record.setClaimRecordId(1);
                }
                AttendanceInstall attendanceInstall = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_extend_id", record.getPointId()));
                if (Objects.isNull(attendanceInstall))
                    record.setIsAttendance(2);
                else {
                    Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                            .eq("content_form_id", record.getContestFormId())
                            .eq("contest_extend_id", record.getPointId()));
                    if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==0)
                        record.setIsAttendance(0);
                    else if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==1){
                        record.setIsAttendance(1);
                        record.setCodeNum(attendance.getAttendanceNumber());
                    }
                }
                if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==3){
                    record.setType(4);
                    continue;
                }else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==5){
                    record.setType(4);
                    continue;
                }
                long beginDevelopTime = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getBeginDevelopTime())
                        .replaceAll("-", ""));
                long overDevelopTime = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getOverDevelopTime())
                        .replaceAll("-", ""));
                long now = Long.parseLong(DateTimeUtil.getStrDateTime3(new Date())
                        .replaceAll("-", ""));
                Long beginApplicationTime = null;
                if (!Objects.isNull(record.getBeginApplicationTime()))
                    beginApplicationTime = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getBeginApplicationTime())
                            .replaceAll("-", ""));
                Long overApplicationTime = null;
                if (!Objects.isNull(record.getOverApplicationTime()))
                    overApplicationTime = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getOverApplicationTime())
                            .replaceAll("-", ""));
                List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", record.getId()).orderByAsc("create_time"));
                if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==0){
                    record.setType(1);
                    continue;
                }
                if (!Objects.isNull(record.getFeeExamine())&&!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==2
                        &&record.getStudentExamine()==1&&!Objects.isNull(record.getIsWorks())&&record.getIsWorks()==1){
                    record.setType(2);
                    continue;
                }


                if (points.get(0).getId().equals(record.getPointId())
                        &&!Objects.isNull(beginApplicationTime)&&!Objects.isNull(overApplicationTime)
                        &&beginApplicationTime<=now&&overApplicationTime>=now){
                    if (Objects.isNull(record.getFeeExamine())||record.getFeeExamine()!=3||record.getFeeExamine()!=5){
                        record.setType(0);
                        continue;
                    }
                }
                else if (beginDevelopTime<=now&& overDevelopTime>=now){
                    record.setType(2);
                    continue;
                }else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==2){
                    record.setType(3);
                    continue;
                }else if (overDevelopTime<now||(!Objects.isNull(record.getIsPromoted())&&record.getIsPromoted()==-1)){
                    record.setType(4);
                    continue;
                }
            }
        }
        return  models;
    }

    @Override
    public StudentToAreaAndGroup student(StudentRegistration student) {
        StudentToAreaAndGroup studentToAreaAndGroup = new StudentToAreaAndGroup();
        //Contest contest = contestMapper.selectById(student.getContestId());
        Student student1 = studentMapper.selectById(student.getStuId());
        List<AreaContestPalace> areaContestPalaces = areaContestPalaceMapper.selectList(new QueryWrapper<AreaContestPalace>()
                .eq("zone_id", student.getContestId()));
        if (Objects.isNull(areaContestPalaces.get(0).getAreaId())){
            studentToAreaAndGroup.setAreaContestPalace(areaContestPalaces.get(0));
        }else {
            for (AreaContestPalace areaContestPalace : areaContestPalaces) {
                if (areaContestPalace.getAreaId().contains(student1.getRegionId().toString()))
                    studentToAreaAndGroup.setAreaContestPalace(areaContestPalace);
            }
            if (Objects.isNull(studentToAreaAndGroup.getAreaContestPalace()))
                throw new MyException("该学员所属区域没有报名赛区！！！");
        }
        List<RegistrationGroup> registrationGroups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", student.getContestId()));
        for (RegistrationGroup registrationGroup : registrationGroups) {
            String idCard = student1.getIdCard();
            long birth = Long.parseLong(IdcardUtil.getBirth(idCard));

            //String s = registrationGroup.getAgeBegin().toString();
            String s = DateTimeUtil.getStrDateTime3(registrationGroup.getAgeBegin());
            long ageBegin = Long.parseLong(s.replaceAll("-", ""));
            String s1 = DateTimeUtil.getStrDateTime3(registrationGroup.getAgeOver());
            //String s1 = registrationGroup.getAgeOver().toString();
            long ageOver = Long.parseLong(s1.replaceAll("-", ""));
            if (ageBegin<=birth&&ageOver>=birth){
                List<GroupCategory> groupCategories = groupCategoryMapper.selectList(new QueryWrapper<GroupCategory>()
                        .eq("group_id", registrationGroup.getId()));
                registrationGroup.setGroupCategories(groupCategories);
                studentToAreaAndGroup.setRegistrationGroup(registrationGroup);
                break;
            }
        }
        if (Objects.isNull(studentToAreaAndGroup.getRegistrationGroup()))
            throw new MyException("该学员年龄不符合该赛事报名年龄！！！");
        return studentToAreaAndGroup;
    }

    @Override
    public StudentToAreaAndGroup studentTeam(ContestFormTeam team) {
        StudentToAreaAndGroup studentToAreaAndGroup = new StudentToAreaAndGroup();
        List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                .eq("team_id", team.getTeamId()).orderByAsc("is_leader"));
        Collections.sort(contestFormTeams, new Comparator<ContestFormTeam>() {
            @Override
            public int compare(ContestFormTeam o1, ContestFormTeam o2) {

                return Integer.parseInt(o1.getBirthday())-Integer.parseInt(o2.getBirthday());
            }
        });
        StudentRegistration studentRegistration = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
                .eq("team_id", team.getTeamId()));
        AreaContestPalace areaContestPalace = areaContestPalaceMapper.selectById(studentRegistration.getZoneId());
        studentToAreaAndGroup.setAreaContestPalace(areaContestPalace);
        RegistrationGroup registrationGroup = registrationGroupMapper.selectById(studentRegistration.getRegistrationGroupId());
        String s = DateTimeUtil.getStrDateTime3(registrationGroup.getAgeBegin());
        long ageBegin = Long.parseLong(s.replaceAll("-", ""));
        String s1 = DateTimeUtil.getStrDateTime3( registrationGroup.getAgeOver());
        long ageOver = Long.parseLong(s1.replaceAll("-", ""));
        List<RegistrationGroup> groups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", registrationGroup.getContestId()));
        Collections.sort(groups, new Comparator<RegistrationGroup>() {
            @Override
            public int compare(RegistrationGroup o1, RegistrationGroup o2) {
                return o1.getBeginTime()-o2.getBeginTime();
            }
        });

        if (registrationGroup.getIsCrossAge()==0){
            for (ContestFormTeam contestFormTeam : contestFormTeams) {
                if (Long.parseLong(contestFormTeam.getBirthday())<ageBegin||Long.parseLong(contestFormTeam.getBirthday())>ageOver){
                    throw new MyException("该团队中有学员年龄不符合该赛事报名年龄！！！");
                }
            }
            studentToAreaAndGroup.setRegistrationGroup(registrationGroup);
        }
        if (registrationGroup.getIsCrossAge()==1){
            for (int i = 0 ;i>=contestFormTeams.size()-1;i--){
                if (Long.parseLong(contestFormTeams.get(i).getBirthday())>ageOver){
                    throw new MyException("该团队中有学员年龄不符合该赛事报名年龄！！！");
                }
            }
            if (Long.parseLong(contestFormTeams.get(contestFormTeams.size()-1).getBirthday())>ageOver){
                for (int j = 0;j<groups.size()-1;j++){
                    String s2 = DateTimeUtil.getStrDateTime3( groups.get(j).getAgeBegin());
                    long begin = Long.parseLong(s2.replaceAll("-", ""));
                    String s3 = DateTimeUtil.getStrDateTime3( groups.get(j).getAgeOver());
                    long over = Long.parseLong(s3.replaceAll("-", ""));
                    if (Long.parseLong(contestFormTeams.get(contestFormTeams.size()-1).getBirthday())>begin&&
                            Long.parseLong(contestFormTeams.get(contestFormTeams.size()-1).getBirthday())<over) {
                        studentToAreaAndGroup.setRegistrationGroup(groups.get(j));
                        break;
                    }
                }
                if (Objects.isNull(studentToAreaAndGroup.getRegistrationGroup()))
                    throw new MyException("该团队中有学员年龄超过该赛事向上跨龄年龄！！！");
            }
            studentToAreaAndGroup.setRegistrationGroup(registrationGroup);
        }
        if (registrationGroup.getIsCrossAge()==2){
            for (ContestFormTeam contestFormTeam : contestFormTeams) {
                if (Long.parseLong(contestFormTeam.getBirthday())<ageBegin){
                    throw new MyException("该团队中有学员年龄不符合该赛事报名年龄！！！");
                }

            }
            if (Long.parseLong(contestFormTeams.get(0).getBirthday())<ageBegin){
                for (int j = 0;j<groups.size()-1;j++){
                    String s2 = DateTimeUtil.getStrDateTime3(groups.get(j).getAgeBegin());
                    long begin = Long.parseLong(s2.replaceAll("-", ""));
                    String s3 = DateTimeUtil.getStrDateTime3(groups.get(j).getAgeOver());
                    long over = Long.parseLong(s3.replaceAll("-", ""));
                    if (Long.parseLong(contestFormTeams.get(0).getBirthday())>begin&&
                            Long.parseLong(contestFormTeams.get(0).getBirthday())<over) {
                        studentToAreaAndGroup.setRegistrationGroup(groups.get(j));
                        break;
                    }
                }
                if (Objects.isNull(studentToAreaAndGroup.getRegistrationGroup()))
                    throw new MyException("该团队中有学员年龄小于该赛事向下跨龄年龄！！！");
            }
            studentToAreaAndGroup.setRegistrationGroup(registrationGroup);
        }
        if (studentRegistration.getRegistrationGroupId().equals(studentToAreaAndGroup.getRegistrationGroup().getId())){
            studentToAreaAndGroup.setIsModify(0);
            List<GroupCategory> groupCategories = groupCategoryMapper.selectList(new QueryWrapper<GroupCategory>()
                    .eq("group_id", studentToAreaAndGroup.getRegistrationGroup().getId()));
            studentToAreaAndGroup.getRegistrationGroup().setGroupCategories(groupCategories);
        }
        else {
            studentToAreaAndGroup.setIsModify(1);
            List<GroupCategory> groupCategories = groupCategoryMapper.selectList(new QueryWrapper<GroupCategory>()
                    .eq("group_id", studentToAreaAndGroup.getRegistrationGroup().getId()));
            studentToAreaAndGroup.getRegistrationGroup().setGroupCategories(groupCategories);
        }
        return studentToAreaAndGroup;
    }

    @Override
    public StudentRegistration studentTeamToForm(ContestFormTeam team) {
        List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                .eq("team_id", team.getTeamId()).orderByAsc("is_leader"));
        StudentRegistration studentRegistration = studentRegistrationMapper.selectById(contestFormTeams.get(0).getContestFormId());
        String str =  "["+studentRegistration.getForm()+"]";
        List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
        studentRegistration.setModels(sysDics);
        return studentRegistration;
    }

    @Override
    public ContestModel matchDetail(Long id) {
        Contest contest = contestMapper.selectById(id);
        Contest parent = contestMapper.selectById(contest.getParentId());
        Organization organization = organizationMapper.selectById(contest.getCreateUserId());
        contest.setOrganName(organization.getName());
        ContestModel contestModel = new ContestModel();
        contestModel.setAgeParticipation(parent.getAgeParticipation());
        contestModel.setRegistrationTime(parent.getRegistrationTime());
        contestModel.setContest(contest);
        EnrtyCompetitionModel model = enrtyCompetitionModelMapper.selectById(contest.getContestEnrollId());
        String sss = "["+model.getForm()+"]";
        String formZi = "["+model.getFormZi()+"]";
        //List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
        List<SysDic> sysDics = JSONObject.parseArray(sss,SysDic.class);
//            JSONArray jsonArray = JSONObject.parseArray(sss);
        List<SysDicData> sysDicDataList =JSONObject.parseArray(formZi,SysDicData.class);
        //List<SysDicData> sysDicDataList =  (List<SysDicData>)JSONArray.parse(formZi);
        if (sysDicDataList.size()>0){
            for (SysDic sysDic : sysDics) {
                ArrayList<SysDicData> sysDicData1 = new ArrayList<>();
                for (SysDicData sysDicData : sysDicDataList) {
                    if (sysDicData.getDicId().equals(sysDic.getId()))
                        sysDicData1.add(sysDicData);
                }
                sysDic.setChildren(sysDicData1);
            }
        }
        contestModel.setSysDics(sysDics);
//        String sss = "["+model.getForm()+"]";
//        List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
//        List<SysDic> collect = sysDics.stream().sorted(Comparator.comparing(e -> e.getModelSort())).collect(Collectors.toList());
//        //List<SysDic> sysDics =  JSONObject.parseArray(model.getForm(),SysDic.class);
//        contestModel.setSysDics(collect);
        List<AreaContestPalace> contestPalaces = areaContestPalaceMapper.selectList(new QueryWrapper<AreaContestPalace>()
                .eq("zone_id", contest.getId()));
        if (contestPalaces.size()>0){
            for (AreaContestPalace contestPalace : contestPalaces) {
                ArrayList<AreaArea> areaAreas = new ArrayList<>();
                if (!Objects.isNull(contestPalace.getPalaceId())){
                    for (String s : contestPalace.getPalaceId().split(",")) {
                        Organization organization1 = organizationMapper.selectById(Long.valueOf(s.trim()));
                        AreaArea areaArea = new AreaArea();
                        areaArea.setId(organization1.getId());
                        areaArea.setName(organization1.getName());
                        areaAreas.add(areaArea);
                    }

                }else {
                    for (String s : contestPalace.getAreaId().split(",")) {
                        AreaArea areaArea = areaAreaMapper.selectById(Long.valueOf(s.trim()));
                        areaAreas.add(areaArea);
                    }
                }
                contestPalace.setAreaAreas(areaAreas);
            }
            contestModel.setAreas(contestPalaces);
        }
        List<RegistrationGroup> registrationGroups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", contest.getId()));
        contestModel.setRegistrationGroups(registrationGroups);
        List<RegistrationCompetitionPoint> registrationCompetitionPoints = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>().eq("contest_id", contest.getId()));
        contestModel.setRegistrationCompetitionPoints(registrationCompetitionPoints);
        return contestModel;
    }

    @Override
    public IPage<Contest> selectpage(PageVo pageVo) {
        IPage<Contest> page = new Page<>(pageVo.getPage(), pageVo.getSize());
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(pageVo.getType()))
            wrapper.eq("contest_type",pageVo.getType());
        wrapper.eq("create_user_id",pageVo.getCreateUserId());
        if (!Objects.isNull(pageVo.getLike())&&!"".equals(pageVo.getLike()))
            wrapper.like("contest_name",pageVo.getLike());
        wrapper.isNull("parent_id");
        wrapper.orderByDesc("create_time");
        page = contestMapper.selectPage(page, wrapper);
        if (!page.getRecords().isEmpty()){
            for (Contest record : page.getRecords()) {
                if (record.getContestType()==1) {
                    List<Contest> contests = contestMapper.selectList(new QueryWrapper<Contest>()
                            .eq("parent_id", record.getId()));
                    record.setZfl(contests);
                }
            }
        }
        return page;
    }

}
