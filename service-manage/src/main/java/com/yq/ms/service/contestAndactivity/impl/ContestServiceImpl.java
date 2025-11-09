package com.yq.ms.service.contestAndactivity.impl;


import cn.hutool.core.util.IdcardUtil;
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
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.StudentToAreaAndGroup;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.area.AreaCityMapper;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    StudentMapper studentMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Override
    public void add(ContestModel contestModel) {
        User user = UserThreadLocal.get();
        Contest contest = contestModel.getContest();
        contest.setCreateUserId(user.getOrganizationId());
        contest.setExamine(0);
        contestMapper.insert(contest);
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        wrapper.eq("contest_name",contest.getContestName());
        Contest one = contestMapper.selectOne(wrapper);
        Long id = one.getId();
        if (contestModel.getAreas().size()>0){
            for (AreaContestPalace area : contestModel.getAreas()) {
                String str = area.getAreaIds().toString();
                String replace = str.replace("[", "");
                String replace1 = replace.replace("]", "");
                if(area.getAreaOrPlace()==0)
                    area.setAreaId(replace1);
                else
                    area.setPalaceId(replace1);
                area.setZoneId(id);
                areaContestPalaceMapper.insert(area);
            }
        }

        if (contestModel.getRegistrationGroups().size()>0){
            for (RegistrationGroup registrationGroup : contestModel.getRegistrationGroups()) {
                registrationGroup.setContestId(id);
                registrationGroupMapper.insert(registrationGroup);
                if (registrationGroup.getGroupCategories().size() > 0) {
                    RegistrationGroup group = registrationGroupMapper.selectOne(
                            new QueryWrapper<RegistrationGroup>().eq("contest_id", registrationGroup.getContestId())
                                    .eq("group_name", registrationGroup.getGroupName()));
                    for (GroupCategory groupCategory : registrationGroup.getGroupCategories()) {
                        groupCategory.setGroupId(group.getId());
                        groupCategoryMapper.insert(groupCategory);
                    }
                }
            }
        }

        if (contestModel.getRegistrationCompetitionPoints().size()>0) {
            for (RegistrationCompetitionPoint point : contestModel.getRegistrationCompetitionPoints()) {
                point.setContestId(id);
                registrationCompetitionPointMapper.insert(point);
            }
        }
    }

    @Override
    public  ContestModel  cupDetail(Long id) {
        ContestModel contestModel = new ContestModel();
        Contest contest = contestMapper.selectById(id);
        contestModel.setContest(contest);
        List<AreaContestPalace> contestPalaces = areaContestPalaceMapper.selectList(new QueryWrapper<AreaContestPalace>()
                .eq("zone_id", id));
        if (contestPalaces.size()>0){
            for (AreaContestPalace contestPalace : contestPalaces) {
                ArrayList<AreaArea> areaAreas = new ArrayList<>();
                if (!Objects.isNull(contestPalace.getPalaceId())){
                    for (String s : contestPalace.getPalaceId().split(",")) {
                        Organization organization = organizationMapper.selectById(Long.valueOf(s.trim()));
                        AreaArea areaArea = new AreaArea();
                        areaArea.setId(organization.getId());
                        areaArea.setName(organization.getName());
                        areaAreas.add(areaArea);
                    }

                }else {
                for (String s : contestPalace.getAreaId().split(",")) {
                    AreaArea areaArea = areaAreaMapper.selectById(Long.valueOf(s.trim()));
                    AreaCity areaCity = areaCityMapper.selectById(areaArea.getPid());
                    contestPalace.setOneId(areaCity.getPid());
                    areaAreas.add(areaArea);
                }
                }
                contestPalace.setAreaAreas(areaAreas);
            }
            contestModel.setAreas(contestPalaces);
        }

        List<RegistrationGroup> registrationGroups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", id));
        if (registrationGroups.size()>0){
            for (RegistrationGroup registrationGroup : registrationGroups) {
                List<GroupCategory> groupCategories = groupCategoryMapper.selectList(new QueryWrapper<GroupCategory>()
                        .eq("group_id", registrationGroup.getId()));
                registrationGroup.setGroupCategories(groupCategories);
            }
        }
        contestModel.setRegistrationGroups(registrationGroups);

        List<RegistrationCompetitionPoint> registrationCompetitionPoints = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>().eq("contest_id", id));
        contestModel.setRegistrationCompetitionPoints(registrationCompetitionPoints);

        return contestModel;
    }

    @Override
    public IPage<Contest> examineList(PageVo vo) {
        IPage<Contest> page =  new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(vo.getType()))
            wrapper.eq("contest_type",vo.getType());
        if (!Objects.isNull(vo.getLike())&&!"".equals(vo.getLike()))
            wrapper.like("contest_name",vo.getLike());
        wrapper.isNotNull("examine");
        page =  contestMapper.selectPage(page,wrapper);
        return page;
    }

    @Override
    public Contest matchDetail(Long id) {
        Contest contest = contestMapper.selectById(id);
        List<Contest> contests = contestMapper.selectList(new QueryWrapper<Contest>().eq("parent_id", id));
        List<ContestModel> contestModels = new ArrayList<>();
        if (contests.size()>0){
            for (Contest con : contests) {
                ContestModel contestModel = new ContestModel();
                contestModel.setContest(con);
                List<AreaContestPalace> contestPalaces = areaContestPalaceMapper.selectList(new QueryWrapper<AreaContestPalace>()
                        .eq("zone_id", con.getId()));
                if (contestPalaces.size()>0){
                    for (AreaContestPalace contestPalace : contestPalaces) {
                        ArrayList<AreaArea> areaAreas = new ArrayList<>();
                        if (!Objects.isNull(contestPalace.getPalaceId())){
                            for (String s : contestPalace.getPalaceId().split(",")) {
                                Organization organization = organizationMapper.selectById(Long.valueOf(s.trim()));
                                AreaArea areaArea = new AreaArea();
                                areaArea.setId(organization.getId());
                                areaArea.setName(organization.getName());
                                areaAreas.add(areaArea);
                            }

                        }else {
                            for (String s : contestPalace.getAreaId().split(",")) {
                                AreaArea areaArea = areaAreaMapper.selectById(Long.valueOf(s.trim()));
                                AreaCity areaCity = areaCityMapper.selectById(areaArea.getPid());
                                contestPalace.setOneId(areaCity.getPid());
                                areaAreas.add(areaArea);
                            }
                        }
                        contestPalace.setAreaAreas(areaAreas);
                    }
                    contestModel.setAreas(contestPalaces);
                }

                List<RegistrationGroup> registrationGroups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                        .eq("contest_id", con.getId()));
                if (registrationGroups.size()>0){
                    for (RegistrationGroup registrationGroup : registrationGroups) {
                        List<GroupCategory> groupCategories = groupCategoryMapper.selectList(new QueryWrapper<GroupCategory>()
                                .eq("group_id", registrationGroup.getId()));
                        registrationGroup.setGroupCategories(groupCategories);
                    }
                }
                contestModel.setRegistrationGroups(registrationGroups);

                List<RegistrationCompetitionPoint> registrationCompetitionPoints = registrationCompetitionPointMapper.selectList(
                        new QueryWrapper<RegistrationCompetitionPoint>().eq("contest_id", con.getId()));
                contestModel.setRegistrationCompetitionPoints(registrationCompetitionPoints);
                contestModels.add(contestModel);
            }
            contest.setContestModels(contestModels);
        }
        return contest;
    }

    @Override
    public void addNew(ContestModel contestModel) {
        //Contest contest = contestModel.getContest();
        //contest.setCreateUserId(contestModel.getOrganizationId());
        if (contestModel.getContestType()==0){
            ContestModel model = contestModel.getModels().get(0);
            Contest contest = model.getContest();
            contest.setCreateUserId(contestModel.getOrganizationId());
            contest.setExamine(0);
            contest.setContestType(0);
            contest.setCreateUserId(contestModel.getOrganizationId());
            contestMapper.insert(contest);
//            QueryWrapper<Contest> wrapper = new QueryWrapper<>();
//            wrapper.eq("contest_name",contest.getContestName());
//            Contest one = contestMapper.selectOne(wrapper);
            Long id = contest.getId();
            if (contestModel.getModels().get(1).getAreas().size()>0){
                Contest contest1 = contestModel.getModels().get(1).getContest();
                contest.setEnableNew(contest1.getEnableNew());
                contest.setEnableSex(contest1.getEnableSex());
                contest.setEntryFee(contest1.getEntryFee());
                contest.setEntryType(contest1.getEntryType());
                contest.setIsFee(contest1.getIsFee());
                contest.setIsNewStudent(contest1.getIsNewStudent());
                contest.setIsSex(contest1.getIsSex());
                contest.setIsUpload(contest1.getIsUpload());
                contest.setGroupNum(contest1.getGroupNum());
                contest.setWorks(contest1.getWorks());
                contest.setContestEnrollId(contest1.getContestEnrollId());
                contest.setWorkLimit(contest1.getWorkLimit());
                contestMapper.updateById(contest);
                for (AreaContestPalace area : contestModel.getModels().get(1).getAreas()) {
                    String str = area.getAreaIds().toString();
                    String replace = str.replace("[", "");
                    String replace1 = replace.replace("]", "");
                    if(area.getAreaOrPlace()==0)
                        area.setAreaId(replace1);
                    else
                        area.setPalaceId(replace1);
                    area.setZoneId(id);
                    areaContestPalaceMapper.insert(area);
                }
            }

            if (contestModel.getModels().get(1).getRegistrationGroups().size()>0){
                for (RegistrationGroup registrationGroup : contestModel.getModels().get(1).getRegistrationGroups()) {
                    registrationGroup.setContestId(id);
                    registrationGroupMapper.insert(registrationGroup);
                    if (registrationGroup.getGroupCategories().size() > 0) {
                        RegistrationGroup group = registrationGroupMapper.selectOne(
                                new QueryWrapper<RegistrationGroup>().eq("contest_id", registrationGroup.getContestId())
                                        .eq("group_name", registrationGroup.getGroupName()));
                        for (GroupCategory groupCategory : registrationGroup.getGroupCategories()) {
                            groupCategory.setGroupId(registrationGroup.getId());
                            groupCategoryMapper.insert(groupCategory);
                        }
                    }
                }
            }

            if (contestModel.getModels().get(1).getRegistrationCompetitionPoints().size()>0) {
                for (int j =0;j<contestModel.getModels().get(1).getRegistrationCompetitionPoints().size();j++){
                    contestModel.getModels().get(1).getRegistrationCompetitionPoints().get(j).setContestId(id);
                    if (j==0){
                        contestModel.getModels().get(1).getRegistrationCompetitionPoints().get(0).setEnable(1);
                    }else
                        contestModel.getModels().get(1).getRegistrationCompetitionPoints().get(j).setEnable(0);
                    registrationCompetitionPointMapper.insert(contestModel.getModels().get(1).getRegistrationCompetitionPoints().get(j));

                }
//                for (RegistrationCompetitionPoint point : contestModel.getModels().get(1).getRegistrationCompetitionPoints()) {
//                    point.setContestId(id);
//                    registrationCompetitionPointMapper.insert(point);
//                }
            }

        }
        else {
            ContestModel model = contestModel.getModels().get(0);
            Contest contest = model.getContest();
            contest.setCreateUserId(contestModel.getOrganizationId());
            contest.setCreateUserId(contestModel.getOrganizationId());
            contest.setContestType(1);
            contest.setExamine(0);
            contestMapper.insert(contest);
            if (contestModel.getModels().size()>1){
                for (int i =1;i<contestModel.getModels().size();i++){
                //for (ContestModel testModel : contestModel.getModels()) {
                    ContestModel contestModel1 = contestModel.getModels().get(i);
                    Contest contest1 = contestModel1.getContest();
                    contest1.setCreateUserId(contestModel.getOrganizationId());
                    contest1.setCreateUserId(contestModel.getOrganizationId());
                    contest1.setExamine(0);
                    contest1.setParentId(contest.getId());
                    contest1.setContestType(1);
                    contestMapper.insert(contest1);
//                    QueryWrapper<Contest> wrapper = new QueryWrapper<>();
//                    wrapper.eq("contest_name",contest.getContestName());
//                    Contest one = contestMapper.selectOne(wrapper);
                    Long id = contest1.getId();
                    if (contestModel.getModels().get(i).getAreas().size()>0){
                        for (AreaContestPalace area : contestModel.getModels().get(i).getAreas()) {
                            String str = area.getAreaIds().toString();
                            String replace = str.replace("[", "");
                            String replace1 = replace.replace("]", "");
                            if(area.getAreaOrPlace()==0)
                                area.setAreaId(replace1);
                            else
                                area.setPalaceId(replace1);
                            area.setZoneId(id);
                            areaContestPalaceMapper.insert(area);
                        }
                    }

                    if (contestModel.getModels().get(i).getRegistrationGroups().size()>0){
                        for (RegistrationGroup registrationGroup : contestModel.getModels().get(i).getRegistrationGroups()) {
                            registrationGroup.setContestId(id);
                            registrationGroupMapper.insert(registrationGroup);
                            if (registrationGroup.getGroupCategories().size() > 0) {
                                RegistrationGroup group = registrationGroupMapper.selectOne(
                                        new QueryWrapper<RegistrationGroup>().eq("contest_id", registrationGroup.getContestId())
                                                .eq("group_name", registrationGroup.getGroupName()));
                                for (GroupCategory groupCategory : registrationGroup.getGroupCategories()) {
                                    groupCategory.setGroupId(registrationGroup.getId());
                                    groupCategoryMapper.insert(groupCategory);
                                }
                            }
                        }
                    }

                    if (contestModel.getModels().get(i).getRegistrationCompetitionPoints().size()>0) {
                        for (int j = 0;j<contestModel.getModels().get(i).getRegistrationCompetitionPoints().size();j++){
                            contestModel.getModels().get(i).getRegistrationCompetitionPoints().get(j).setContestId(id);
                            if (j==0)
                                contestModel.getModels().get(i).getRegistrationCompetitionPoints().get(0).setEnable(1);

                            else
                                contestModel.getModels().get(i).getRegistrationCompetitionPoints().get(j).setEnable(0);
                            registrationCompetitionPointMapper.insert(contestModel.getModels().get(i).getRegistrationCompetitionPoints().get(j));
                        }

//                        for (RegistrationCompetitionPoint point : contestModel.getModels().get(i).getRegistrationCompetitionPoints()) {
//                            point.setContestId(id);
//                            registrationCompetitionPointMapper.insert(point);
//                        }
                    }

                }
            }

        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void editNew(ContestModel contestModel) {
        if (contestModel.getContestType()==0){
            ContestModel model = contestModel.getModels().get(0);
            Contest contest = model.getContest();
            if (!Objects.isNull(contestModel.getOneMore()))
                contest.setExamine(0);
            contestMapper.updateById(contest);
            Long id = contest.getId();
            if (contestModel.getModels().get(1).getAreas().size()>0){
                contestMapper.updateById(contestModel.getModels().get(1).getContest());
                for (AreaContestPalace area : contestModel.getModels().get(1).getAreas()) {
                    if (!Objects.isNull(area.getAreaIds())) {
                        String str = area.getAreaIds().toString();
                        String replace = str.replace("[", "");
                        String replace1 = replace.replace("]", "");
                        if (area.getAreaOrPlace() == 0)
                            area.setAreaId(replace1);
                        else
                            area.setPalaceId(replace1);
                    }
                        area.setZoneId(id);
                    if (Objects.isNull(area.getId()))
                        areaContestPalaceMapper.insert(area);
                    else
                        areaContestPalaceMapper.updateById(area);
                }
            }

            if (contestModel.getModels().get(1).getRegistrationGroups().size()>0){
                for (RegistrationGroup registrationGroup : contestModel.getModels().get(1).getRegistrationGroups()) {
                    registrationGroup.setContestId(id);
                    if (Objects.isNull(registrationGroup.getId()))
                        registrationGroupMapper.insert(registrationGroup);
                    else
                        registrationGroupMapper.updateById(registrationGroup);

                    if (registrationGroup.getGroupCategories().size() > 0) {

                        for (GroupCategory groupCategory : registrationGroup.getGroupCategories()) {
                            groupCategory.setGroupId(registrationGroup.getId());
                            if (Objects.isNull(groupCategory.getId()))
                                groupCategoryMapper.insert(groupCategory);
                            else
                                groupCategoryMapper.updateById(groupCategory);
                        }
                    }
                }
            }

            if (contestModel.getModels().get(1).getRegistrationCompetitionPoints().size()>0) {
                for (RegistrationCompetitionPoint point :contestModel.getModels().get(1).getRegistrationCompetitionPoints()) {
                    point.setContestId(id);
                    if (Objects.isNull(point.getId())) {
                        point.setEnable(0);
                        registrationCompetitionPointMapper.insert(point);
                    }
                    else
                        registrationCompetitionPointMapper.updateById(point);
                }
            }

        }
        else {
            ContestModel model = contestModel.getModels().get(0);
            Contest contest = model.getContest();
            if (!Objects.isNull(contestModel.getOneMore()))
                contest.setExamine(0);
            if (Objects.isNull(contest.getId())){
                contest.setCreateUserId(contestModel.getOrganizationId());
                contestMapper.insert(contest);
                }
            else
                contestMapper.updateById(contest);

            if (contestModel.getModels().size()>1){
                for (int i =1;i<contestModel.getModels().size();i++){
                    //for (ContestModel testModel : contestModel.getModels()) {
                    ContestModel contestModel1 = contestModel.getModels().get(i);
                    Contest contest1 = contestModel1.getContest();
                    if (!Objects.isNull(contestModel.getOneMore()))
                        contest1.setExamine(0);
                    if (Objects.isNull(contest1.getId())){
                        contest1.setCreateUserId(contestModel.getOrganizationId());
                        contest1.setExamine(0);
                        contestMapper.insert(contest1);
                    }
                    else
                        contestMapper.updateById(contest1);
//                    QueryWrapper<Contest> wrapper = new QueryWrapper<>();
//                    wrapper.eq("contest_name",contest.getContestName());
//                    Contest one = contestMapper.selectOne(wrapper);
                    Long id = contest1.getId();
                    if (contestModel.getModels().get(i).getAreas().size()>0){
                        for (AreaContestPalace area : contestModel.getModels().get(i).getAreas()) {
                            if (!Objects.isNull(area.getAreaIds())) {
                                String str = area.getAreaIds().toString();
                                String replace = str.replace("[", "");
                                String replace1 = replace.replace("]", "");
                                if (area.getAreaOrPlace() == 0)
                                    area.setAreaId(replace1);
                                else
                                    area.setPalaceId(replace1);
                            }
                            area.setZoneId(id);
                            if (Objects.isNull(area.getId()))
                                areaContestPalaceMapper.insert(area);
                            else
                                areaContestPalaceMapper.updateById(area);

                        }
                    }

                    if (contestModel.getModels().get(i).getRegistrationGroups().size()>0){
                        for (RegistrationGroup registrationGroup : contestModel.getModels().get(i).getRegistrationGroups()) {
                            registrationGroup.setContestId(id);
                            if (Objects.isNull(registrationGroup.getId()))
                                registrationGroupMapper.insert(registrationGroup);
                            else
                                registrationGroupMapper.updateById(registrationGroup);
                            if (registrationGroup.getGroupCategories().size() > 0) {
                                RegistrationGroup group = registrationGroupMapper.selectOne(
                                        new QueryWrapper<RegistrationGroup>().eq("contest_id", registrationGroup.getContestId())
                                                .eq("group_name", registrationGroup.getGroupName()));
                                for (GroupCategory groupCategory : registrationGroup.getGroupCategories()) {
                                    if (Objects.isNull(groupCategory.getCategoryName()))
                                        throw new MyException("类别名不能为空!!!");
                                    groupCategory.setGroupId(registrationGroup.getId());
                                    if (Objects.isNull(groupCategory.getId())){
                                        groupCategoryMapper.insert(groupCategory);
                                    }
                                    else{
                                        groupCategoryMapper.updateById(groupCategory);
                                    }
                                }
                            }
                        }
                    }

                    if (contestModel.getModels().get(i).getRegistrationCompetitionPoints().size()>0) {
                        for (RegistrationCompetitionPoint point : contestModel.getModels().get(i).getRegistrationCompetitionPoints()) {
                            point.setContestId(id);
                            if (Objects.isNull(point.getId())){
                                point.setEnable(0);
                                registrationCompetitionPointMapper.insert(point);
                            }
                            else
                                registrationCompetitionPointMapper.updateById(point);
                        }
                    }

                }
            }

        }


    }

    @Override
    public IPage<Contest> passContestList(EventDynamicsModel vo) {
        IPage<Contest> page =  new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(vo.getOrganizationId()))
            wrapper.eq("create_user_id",vo.getOrganizationId());
        if (!Objects.isNull(vo.getType()))
            wrapper.eq("contest_type",vo.getType());
        if (!Objects.isNull(vo.getLike())&&!"".equals(vo.getLike()))
            wrapper.like("contest_name",vo.getLike());
        wrapper.isNull("parent_id");
        if (vo.getExamineType()==0)
            wrapper.in("examine",1,2);
        else
            wrapper.eq("examine",0);
        wrapper.orderByDesc("create_time");
        page =  contestMapper.selectPage(page,wrapper);
        return page;
    }

    @Override
    public List<ActivityData> contestEvery(EventDynamicsModel eventDynamicsModel) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        String format = dateFormat.format(eventDynamicsModel.getActivityDate());
        List<ActivityData> data = new ArrayList<>();
        if (eventDynamicsModel.getType()==0){
            List<Contest> contests = contestMapper.selectList(new QueryWrapper<Contest>()
                    .eq("contest_type", 0).eq("examine", 1));
            for (Contest contest : contests) {
                ActivityData activityData = new ActivityData();
                Integer ints = contestMapper.contestEvery(contest.getId(),format);
                activityData.setName(contest.getContestName());
                activityData.setSum(ints);
                data.add(activityData);
            }

        }else {
            List<Contest> contests = contestMapper.selectList(new QueryWrapper<Contest>()
                    .eq("contest_type", 1).eq("examine", 1)
                    .isNull("parent_id"));
            for (Contest contest : contests) {
                ActivityData activityData = new ActivityData();
                List<Contest> contest_type = contestMapper.selectList(new QueryWrapper<Contest>()
                        .eq("parent_id", contest.getId()));
                Integer sum = 0;
                for (Contest contest1 : contest_type) {
                    Integer ints = contestMapper.contestEvery(contest1.getId(),format);
                    sum=sum + ints;
                }
                activityData.setName(contest.getContestName());
                activityData.setSum(sum);
                data.add(activityData);
            }

        }
        return data;
    }

    @Override
    public List<ActivityData> contestEveryDetail(EventDynamicsModel eventDynamicsModel,List<String> time) {
        ArrayList<ActivityData> activityData = new ArrayList<>();
        Contest contest = contestMapper.selectById(eventDynamicsModel.getId());
        for (String s : time) {
            ActivityData data = new ActivityData();
            if (eventDynamicsModel.getType()==0){
                Integer integer = contestMapper.contestEvery(contest.getId(),s);
                data.setTime(s);
                data.setSum(integer);
            }else {
                List<Contest> contest_type = contestMapper.selectList(new QueryWrapper<Contest>()
                        .eq("parent_id", contest.getId()));
                Integer sum = 0;
                for (Contest contest1 : contest_type) {
                    Integer ints = contestMapper.contestEvery(contest1.getId(),s);
                    sum=sum + ints;
                }
                data.setTime(s);
                data.setSum(sum);
            }
            activityData.add(data);
        }
        return activityData;
    }

    @Override
    public IPage<StudentRegistration> contestEveryUser(EventDynamicsModel eventDynamicsModel) {
        IPage<StudentRegistration> page =  new Page<>(eventDynamicsModel.getPage(),eventDynamicsModel.getSize());
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        String format = dateFormat.format(eventDynamicsModel.getActivityDate());
        page =  contestMapper.contestEveryUser(page,eventDynamicsModel.getId(),format,eventDynamicsModel.getType());
        return page;
    }

    @Override
    public StudentToAreaAndGroup student(StudentRegistration student) {
        StudentToAreaAndGroup studentToAreaAndGroup = new StudentToAreaAndGroup();
        //Contest contest = contestMapper.selectById(student.getContestId());
        Student student1 = studentMapper.selectOne(new QueryWrapper<Student>()
                .eq("id_card", student.getIdCard()));
        //Student student1 = studentMapper.selectById(student.getStuId());
        List<AreaContestPalace> areaContestPalaces = areaContestPalaceMapper.selectList(new QueryWrapper<AreaContestPalace>()
                .eq("zone_id", student.getContestId()));
        for (AreaContestPalace areaContestPalace : areaContestPalaces) {
            if (areaContestPalace.getAreaId().contains(student1.getRegionId().toString()))
                studentToAreaAndGroup.setAreaContestPalace(areaContestPalace);
        }
        if (Objects.isNull(studentToAreaAndGroup.getAreaContestPalace()))
            throw new MyException("该学员所属区域没有报名赛区！！！");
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
    public Contest details(Long id) {
        Contest contest = contestMapper.selectById(id);
        return contest;
    }

}
