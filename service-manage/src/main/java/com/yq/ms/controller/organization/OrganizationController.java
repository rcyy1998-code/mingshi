package com.yq.ms.controller.organization;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.ActivityContestTeacher;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.teacher.*;
import com.yq.ms.mapper.jw.JwSpecialityMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityMapper;
import com.yq.ms.service.contestAndactivity.ActivityContestTeacherService;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.service.jw.*;
import com.yq.ms.service.organization.OrganizationService;
import com.yq.ms.service.teacher.TeacherAllocationRecordService;
import com.yq.ms.service.teacher.TeacherAppointRecordService;
import com.yq.ms.service.teacher.TeacherInformationService;
import com.yq.ms.service.teacher.TeacherTeamMemberService;
import com.yq.ms.vo.OrganizationVo;
import com.yq.ms.vo.TeacherInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 组织/机构表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/organization")
public class OrganizationController {

    @Resource
    OrganizationService organizationService;

    @Resource
    TeacherInformationService teacherInformationService;

    @Resource
    JwSemesterCourseService jwSemesterCourseService;
    @Resource
    ContestService contestService;
    @Resource
    ActivityService activityService;
    @Resource
    TeacherTeamMemberService teacherTeamMemberService;
    @Resource
    ActivityContestTeacherService activityContestTeacherService;
    @Resource
    JwSemesterClassroomCourseService jwSemesterClassroomCourseService;
    @Resource
    JwSemesterCourseUserService jwSemesterCourseUserService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    TeacherAllocationRecordService teacherAllocationRecordService;
    @Resource
    TeacherAppointRecordService teacherAppointRecordService;
    @Resource
    JwSemesterService jwSemesterService;
    @Resource
    JwCourseService jwCourseService;
    @Resource
    JwSpecialityService jwSpecialityService;
    @Resource
    TeacherJwSpecialityMapper teacherJwSpecialityMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @PostMapping("page")
    public ApiResult page(@RequestBody OrganizationVo pageVo){
        IPage<Organization> page = organizationService.page(pageVo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody Organization organization){
        organizationService.add(organization);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody Organization organization){
        organizationService.update(organization);
        return  ApiResult.ok();
    }
    @PostMapping("audit")
    public ApiResult audit(@RequestBody Organization organization){
        organizationService.audit(organization);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody Organization organization){
        organizationService.delete(organization);
        return  ApiResult.ok();
    }

    @PostMapping("cxzxq")
    public ApiResult cxzxq(){
        List<Organization> cxzxq = organizationService.cxzxq();
        return  ApiResult.ok().data(cxzxq);
    }

    /**
     * 查询名师数量列表
     * @return
     */
    @PostMapping("cxmssl")
    public ApiResult cxmssl(@RequestBody PageVo vo){
        Page<TeacherInformation> page = new Page<>(vo.getPage(), vo.getSize());
        page =teacherInformationService.page(page,new QueryWrapper<TeacherInformation>().eq("newest",1)
                .eq("type", 3).eq("state",0).eq("organization_id",vo.getId()));
        for (int i = 0; i < page.getRecords().size(); i++) {
            Organization organization = organizationService.getById(page.getRecords().get(i).getOrganizationId());
            if (organization!=null){
                page.getRecords().get(i).setOrganizationName(organization.getName());
            }

            QueryWrapper<TeacherTeamMember> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("ms_id",page.getRecords().get(i).getId());
            queryWrapper1.eq("audit_state",1);
            queryWrapper1.eq("ms_audit_state",1);
            Long aLong = teacherTeamMemberService.count(queryWrapper1);
            page.getRecords().get(i).setQxjssl(aLong);
            page.getRecords().get(i).setJsSum(aLong);

            PageVo vo2 = new PageVo();
            vo2.setId(page.getRecords().get(i).getId());
            List<TeacherAppointRecord> list = teacherAppointRecordService.list(vo2);
            page.getRecords().get(i).setZdSum((long)list.size());

//            List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                    .eq("teacher_id", page.getRecords().get(i).getId())
//                    .eq("teacher_type",1)
//                    .eq("audit_state",1)
//                    .groupBy("organization_id"));
//            page.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());

            Long id = page.getRecords().get(i).getId();
            QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("teacher_id",id);
            List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
            String zgzc="";
            for (int j = 0; j < teacherJwSpecialities.size(); j++) {
                TeacherJwSpeciality teacherJwSpeciality = teacherJwSpecialities.get(j);
                Long jwSpecialityDlId = teacherJwSpeciality.getJwSpecialityDlId();
                Long jwSpecialityZyId = teacherJwSpeciality.getJwSpecialityZyId();
                JwSpeciality dl = jwSpecialityMapper.selectById(jwSpecialityDlId);
                JwSpeciality zy = jwSpecialityMapper.selectById(jwSpecialityZyId);
                String s7 = teacherJwSpeciality.getS7();
                if (zgzc.equals("")){
                    zgzc=dl.getName()+"-"+zy.getName();
                }else{
                    zgzc=zgzc+","+dl.getName()+"-"+zy.getName();
                }
            }
            page.getRecords().get(i).setZgzc(zgzc);
        }
        return  ApiResult.success(page);
    }

    /**
     * 查询教师数量列表
     * @return
     */
    @PostMapping("cxjssl")
    public ApiResult cxjssl(@RequestBody PageVo vo){
        Page<TeacherInformation> page = new Page<>(vo.getPage(), vo.getSize());
        page =teacherInformationService.page(page,new QueryWrapper<TeacherInformation>()
                .eq("type", 1).eq("newest",1).eq("organization_id",vo.getId()));
        for (int i = 0;i<page.getRecords().size();i++) {
            Organization byId = organizationService.getById(page.getRecords().get(i).getOrganizationId());
            page.getRecords().get(i).setOrganizationName(byId.getName());
            Long ss = activityContestTeacherService.count(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", page.getRecords().get(i).getId()).isNull("activity_id"));
            page.getRecords().get(i).setSsSum(ss);
            Long hd = activityContestTeacherService.count(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", page.getRecords().get(i).getId()).isNull("contest_id"));
            page.getRecords().get(i).setHdSum(hd);
            TeacherInformationVo vo1 = new TeacherInformationVo();
            vo1.setId(page.getRecords().get(i).getId());
            List<TeacherInformation> informations = teacherTeamMemberService.list1(vo1);
            page.getRecords().get(i).setMsSum((long) informations.size());
            List<JwSemesterClassroomCourse> courses = jwSemesterClassroomCourseService.list(new QueryWrapper<JwSemesterClassroomCourse>()
                    .eq("teacher_id", page.getRecords().get(i).getId()).groupBy("semester_id","organization_id","course_id"));
            page.getRecords().get(i).setKcSum((long) courses.size());

            List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
                            .eq("teacher_id", page.getRecords().get(i).getId())
                            .eq("teacher_type",1)
                            .eq("audit_state",1)
                            .groupBy("organization_id"));
            page.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
        }
        return  ApiResult.success(page);
    }

    /**
     * 查询课程数量列表
     * @return
     */
    @PostMapping("cxkcsl")
    public ApiResult cxkcsl(@RequestBody PageVo vo){
        Page<JwCourse> page = new Page<>(vo.getPage(), vo.getSize());
        page =jwCourseService.page(page,new QueryWrapper<JwCourse>()
                .eq("organization_id",vo.getId()));
        if (!page.getRecords().isEmpty()) {
            for (JwCourse record : page.getRecords()) {
                long count = jwSemesterCourseUserService.count(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", record.getId()));
                record.setBmrs(count);
                JwSpeciality byId = jwSpecialityService.getById(record.getDlId());
                JwSpeciality byId1 = jwSpecialityService.getById(record.getZyId());
                record.setDlName(byId.getName());
                record.setZyName(byId1.getName());
                List<JwSemesterCourse> list = jwSemesterCourseService.list(new QueryWrapper<JwSemesterCourse>().eq("course_id", record.getId())

                        .orderByDesc("create_time"));
                if (!list.isEmpty()){
                    JwSemester byId2 = jwSemesterService.getById(list.get(0).getSemesterId());
                    record.setSemesterId(byId2.getId());
                    record.setXqName(byId2.getName());
                }
            }
        }
        return  ApiResult.success(page);
    }

    /**
     * 查询赛事数量列表
     * @return
     */
    @PostMapping("cxsssl")
    public ApiResult cxsssl(@RequestBody PageVo vo){
        Page<Contest> page = new Page<>(vo.getPage(), vo.getSize());
        page = contestService.page(page,new QueryWrapper<Contest>()
                .eq("create_user_id",vo.getId())
                .eq("examine",1)
                .isNull("parent_id"));
        if (!page.getRecords().isEmpty()) {
            for (Contest record : page.getRecords()) {
                long contestId = studentRegistrationService.count(new QueryWrapper<StudentRegistration>().eq("contest_id", record.getId()));
                record.setBmrs(contestId);
                Organization byId = organizationService.getById(record.getCreateUserId());
                record.setOrganizationName(byId.getName());
            }
        }
        return  ApiResult.success(page);
    }

    /**
     * 查询活动数量列表
     * @return
     */
    @PostMapping("cxhdsl")
    public ApiResult cxhdsl(@RequestBody PageVo vo){
        Page<Activity> page = new Page<>(vo.getPage(), vo.getSize());
        page =activityService.page(page,new QueryWrapper<Activity>()
                .eq("position_id",vo.getId()));
        if (!page.getRecords().isEmpty()) {
            for (Activity record : page.getRecords()) {
                long contestId = studentRegistrationService.count(new QueryWrapper<StudentRegistration>().eq("activity_id", record.getId()));
                record.setBmrs(contestId);
                Organization byId = organizationService.getById(record.getPositionId());
                record.setOrganizationName(byId.getName());
            }
        }
        return  ApiResult.success(page);
    }

}

