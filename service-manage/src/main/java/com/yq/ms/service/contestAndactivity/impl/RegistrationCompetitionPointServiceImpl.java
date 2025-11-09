package com.yq.ms.service.contestAndactivity.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.service.contestAndactivity.RegistrationCompetitionPointService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 报名赛点 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class RegistrationCompetitionPointServiceImpl extends ServiceImpl<RegistrationCompetitionPointMapper, RegistrationCompetitionPoint> implements RegistrationCompetitionPointService {
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Resource
    ContestFormTeamMapper contestFormTeamMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    UserMapper userMapper;
    @Resource
    EnrtyCompetitionModelMapper enrtyCompetitionModelMapper;
    @Resource
    AreaContestPalaceMapper areaContestPalaceMapper;
    @Resource
    AreaAreaMapper areaAreaMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Override
    public IPage<StudentRegistration> pageExamine(EventDynamicsModel vo) {
        IPage<StudentRegistration> page = new Page<>(vo.getPage(), vo.getSize());
        //RegistrationCompetitionPoint registrationCompetitionPoint = registrationCompetitionPointMapper.selectById(vo.getId());
        Contest contest = contestMapper.selectById(vo.getId());
        Organization organization = organizationMapper.selectById(contest.getCreateUserId());
        //vo.setId(registrationCompetitionPoint.getContestId());
        page = registrationCompetitionPointMapper.pageExamine(page, vo);
        if (page.getRecords().size()>0){
            for (StudentRegistration registration : page.getRecords()) {
                User user = userMapper.selectById(registration.getCreateUserId());
                registration.setNickname(user.getWechatName());
                registration.setNickPhone(user.getPhone());
                registration.setOrganName(organization.getName());
                String str = "[" + registration.getForm() + "]";
                List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
                //List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(str);
                registration.setModels(sysDics);
                if (registration.getEntryType() == 2) {
                    List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                            .eq("team_id", registration.getTeamId())
                            .orderByAsc("is_leader")
                    );
                    registration.setTeams(contestFormTeams);

                }
            }
        }
        return page;
    }

    @Override
    public IPage<StudentRegistration> pageExamineRefuse(EventDynamicsModel vo) {
        IPage<StudentRegistration> page = new Page<>(vo.getPage(), vo.getSize());
        RegistrationCompetitionPoint registrationCompetitionPoint = registrationCompetitionPointMapper.selectById(vo.getId());
        Contest contest = contestMapper.selectById(registrationCompetitionPoint.getContestId());
        Organization organization = organizationMapper.selectById(contest.getCreateUserId());
        vo.setId(registrationCompetitionPoint.getContestId());
        page =  registrationCompetitionPointMapper.pageExamineRefuse(page,vo);
        if (page.getRecords().size()>0){
            for (StudentRegistration registration : page.getRecords()) {
                User user = userMapper.selectById(registration.getCreateUserId());
                registration.setNickname(user.getWechatName());
                registration.setNickPhone(user.getPhone());
                registration.setOrganName(organization.getName());
                String str = "[" + registration.getForm() + "]";
                List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
                //List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(str);
                registration.setModels(sysDics);
                if (registration.getEntryType() == 2) {
                    List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                            .eq("team_id", registration.getTeamId())
                            .orderByAsc("is_leader")
                    );
                    registration.setTeams(contestFormTeams);

                }
            }
        }
        return page;
    }

    @Override
    public StudentRegistration detail(StudentRegistration studentRegistration) {
        StudentRegistration registration = studentRegistrationMapper.selectById(studentRegistration.getId());
        User user = userMapper.selectById(registration.getCreateUserId());
        registration.setNickname(user.getWechatName());
        registration.setNickPhone(user.getPhone());
        String str = "["+registration.getForm()+"]";
        List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
        //List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(str);
        registration.setModels(sysDics);
        if (registration.getEntryType()==2){
            List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                    .eq("team_id", registration.getTeamId())
                    .orderByAsc("is_leader")
            );
            registration.setTeams(contestFormTeams);
        }
        return registration;
    }

    @Override
    public StudentRegistration application(Long id) {
        StudentRegistration registration =  registrationCompetitionPointMapper.application(id);
        String str = "["+registration.getForm()+"]";
        List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
        //List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(str);
        registration.setModels(sysDics);
        if (registration.getEntryType()==2){
            List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                    .eq("team_id", registration.getTeamId())
                    .orderByAsc("is_leader")
            );
            registration.setTeams(contestFormTeams);
        }
        return registration;
    }

    @Override
    public ContestModel cupDetails(Long id) {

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
                for (String s : contestPalace.getAreaId().split(",")) {

                    AreaArea areaArea = areaAreaMapper.selectById(Long.valueOf(s.trim()));
                    areaAreas.add(areaArea);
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
}
