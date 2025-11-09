package com.yq.ms.service.contestAndactivity.impl;

import cn.hutool.core.util.IdcardUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.student.Student;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.contestAndactivity.StudentRegistrationExtendService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.RandomNumber;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <p>
 * 学生报名表-扩展表  暂存批量报名数据 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-11-14
 */
@Service
public class StudentRegistrationExtendServiceImpl extends ServiceImpl<StudentRegistrationExtendMapper, StudentRegistrationExtend> implements StudentRegistrationExtendService {
    @Resource
    StudentRegistrationExtendMapper studentRegistrationExtendMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    ContestFormTeamMapper contestFormTeamMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    AreaContestPalaceMapper areaContestPalaceMapper;
    @Resource
    GroupCategoryMapper groupCategoryMapper;
    @Resource
    BatchRegistrationMessageMapper batchRegistrationMessageMapper;
    @Override
    public void add(StudentRegistrationExtend studentRegistrationExtend) throws JsonProcessingException {
        Contest contest1 = contestMapper.selectById(studentRegistrationExtend.getContestId());
        List<SysDic> models = studentRegistrationExtend.getModels();
        for (SysDic model : models) {
            if (model.getEntryStr().equals("姓名"))
                studentRegistrationExtend.setStuName(model.getParameter());
            if (model.getEntryStr().equals("联系方式"))
                studentRegistrationExtend.setPhone(model.getParameter());
            if (model.getEntryStr().equals("登记照"))
                studentRegistrationExtend.setImg(model.getParameter());
            if (model.getEntryStr().equals("身份证号"))
                studentRegistrationExtend.setIdCard(model.getParameter());
            if (model.getEntryStr().equals("性别"))
                studentRegistrationExtend.setSex(model.getParameter());
        }
        List<RegistrationGroup> groups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", studentRegistrationExtend.getContestId()));

        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(models);
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistrationExtend.setForm(replace1);
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id",studentRegistrationExtend.getContestId())
                        .orderByAsc("create_time"));
        studentRegistrationExtend.setPointId(points.get(0).getId());
        studentRegistrationExtendMapper.insert(studentRegistrationExtend);

        BatchRegistrationMessage batchRegistrationMessage = batchRegistrationMessageMapper.selectById(studentRegistrationExtend.getBatchId());
        batchRegistrationMessage.setExtendId(studentRegistrationExtend.getId());
        batchRegistrationMessage.setName(studentRegistrationExtend.getStuName());
        batchRegistrationMessage.setPhone(studentRegistrationExtend.getPhone());
        batchRegistrationMessageMapper.updateById(batchRegistrationMessage);

        if (studentRegistrationExtend.getEntryType()==2){
            for (BatchRegistrationMessage team : studentRegistrationExtend.getTeams()) {
                if (!Objects.isNull(team.getUsername()))
                    team.setName(team.getUsername());
                if (!Objects.isNull(team.getMobile()))
                    team.setPhone(team.getMobile());
                batchRegistrationMessageMapper.updateById(team);
            }

//            ContestFormTeam contestFormTeam = new ContestFormTeam();
//            contestFormTeam.setIsLeader(1);
//            contestFormTeam.setState(0);
//            contestFormTeam.setHasCancel(0);
//            //contestFormTeam.setCreateUserId(user.getId());
//            for (SysDic model : models) {
//                if (model.getEntryStr().equals("姓名"))
//                    contestFormTeam.setUsername(model.getParameter());
//                if (model.getEntryStr().equals("联系方式"))
//                    contestFormTeam.setMobile(model.getParameter());
//                if (model.getEntryStr().equals("登记照"))
//                    contestFormTeam.setImg(model.getParameter());
//                if (model.getEntryStr().equals("身份证号"))
//                    contestFormTeam.setIdCard(model.getParameter());
//                if (model.getEntryStr().equals("性别"))
//                    contestFormTeam.setSex(model.getParameter());
//            }
//            long random = RandomNumber.getRandom();
//            studentRegistrationExtend.setTeamId(random);
//            studentRegistrationExtend.setIsFormal(0);
//            studentRegistrationExtendMapper.updateById(studentRegistrationExtend);
//            contestFormTeam.setContestFormId(studentRegistrationExtend.getId());
//            contestFormTeam.setLimitNum(studentRegistrationExtend.getMembersNumber()+1);
//            contestFormTeam.setStudentId(studentRegistrationExtend.getStuId());
//            contestFormTeam.setContestId(studentRegistrationExtend.getContestId());
//            String birth = IdcardUtil.getBirth(studentRegistrationExtend.getIdCard());
//            contestFormTeam.setBirthday(birth);
//            contestFormTeam.setTeamId(random);
//            contestFormTeamMapper.insert(contestFormTeam);
//            for (ContestFormTeam team : studentRegistrationExtend.getTeams()) {
//                team.setTeamId(random);
//                team.setContestFormId(studentRegistrationExtend.getId());
//                team.setIsLeader(2);
//                team.setContestId(contest1.getId());
////                Student student1 = studentMapper.selectOne(new QueryWrapper<Student>()
////                        .eq("id_card", team.getIdCard()));
////                team.setCreateUserId(student1.getUserId());
//                contestFormTeamMapper.insert(team);
//            }
        }
    }

    @Override
    public StudentRegistrationExtend entryMessageDetail(EventDynamicsModel vo) {
        StudentRegistrationExtend studentRegistration =  studentRegistrationExtendMapper.selectById(vo.getId());
            Contest contest = contestMapper.selectById(studentRegistration.getContestId());
            Organization organization = organizationMapper.selectById(contest.getCreateUserId());
            studentRegistration.setOrganName(organization.getName());
            if (!Objects.isNull(studentRegistration.getZoneId())){
                AreaContestPalace areaContestPalace = areaContestPalaceMapper.selectById(studentRegistration.getZoneId());
                studentRegistration.setZoneName(areaContestPalace.getEntryAreaName());
            }
            if (!Objects.isNull(studentRegistration.getRegistrationGroupId())){
            RegistrationGroup registrationGroup = registrationGroupMapper.selectById(studentRegistration.getRegistrationGroupId());
            studentRegistration.setRegistrationGroupName(registrationGroup.getGroupName());

            }
            if (!Objects.isNull(studentRegistration.getRegistrationGroupTypeId())){
                GroupCategory groupCategory = groupCategoryMapper.selectById(studentRegistration.getRegistrationGroupTypeId());
                studentRegistration.setGroupCateName(groupCategory.getCategoryName());
            }
        if (!Objects.isNull(studentRegistration.getIdCard())) {
            int ageByIdCard = IdcardUtil.getAgeByIdCard(studentRegistration.getIdCard());
            studentRegistration.setAge(ageByIdCard);
        }
//        if (studentRegistration.getEntryType()==2){
//            List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
//                    .eq("team_id", studentRegistration.getTeamId()).eq("is_leader", 2));
//            studentRegistration.setTeams(contestFormTeams);
//        }

        return studentRegistration;
    }

    @Override
    public void updateto(StudentRegistrationExtend studentRegistrationExtend) throws JsonProcessingException {
        if (!Objects.isNull(studentRegistrationExtend.getModels())){
        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(studentRegistrationExtend.getModels());
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistrationExtend.setForm(replace1);
        }
        studentRegistrationExtendMapper.updateById(studentRegistrationExtend);
        BatchRegistrationMessage batchRegistrationMessage = batchRegistrationMessageMapper.selectById(studentRegistrationExtend.getBatchId());
        if (!Objects.isNull(studentRegistrationExtend.getStuName()))
            batchRegistrationMessage.setName(studentRegistrationExtend.getStuName());
        if (!Objects.isNull(studentRegistrationExtend.getPhone()))
            batchRegistrationMessage.setPhone(studentRegistrationExtend.getPhone());
        if (!Objects.isNull(studentRegistrationExtend.getStuName())||!Objects.isNull(studentRegistrationExtend.getPhone()))
            batchRegistrationMessageMapper.updateById(batchRegistrationMessage);

        if (studentRegistrationExtend.getEntryType()==2){
            StudentRegistrationExtend studentRegistrationExtend1 = studentRegistrationExtendMapper.selectById(studentRegistrationExtend.getId());

            ContestFormTeam formId = contestFormTeamMapper.selectOne(new QueryWrapper<ContestFormTeam>()
                    .eq("contest_form_id", studentRegistrationExtend.getId()).eq("is_leader",1));
            if (studentRegistrationExtend.getEntryType()==2) {
                for (BatchRegistrationMessage team : studentRegistrationExtend.getTeams()) {
                    if (!Objects.isNull(team.getUsername()))
                        team.setName(team.getUsername());
                    if (!Objects.isNull(team.getMobile()))
                        team.setPhone(team.getMobile());
                    batchRegistrationMessageMapper.updateById(team);
                }
            }
        }

    }


}
