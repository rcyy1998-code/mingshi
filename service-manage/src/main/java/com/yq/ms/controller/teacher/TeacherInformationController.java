package com.yq.ms.controller.teacher;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.ActivityContestTeacher;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.teacher.*;
import com.yq.ms.mapper.jw.JwSpecialityMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityMapper;
import com.yq.ms.service.contestAndactivity.ActivityContestTeacherService;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.service.jw.JwSemesterClassroomCourseService;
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
import java.util.stream.Collectors;

/**
 * <p>
 * 老师信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-information")
public class TeacherInformationController {

    @Resource
    TeacherInformationService teacherInformationService;
    @Resource
    ActivityContestTeacherService activityContestTeacherService;
    @Resource
    ContestService contestService;
    @Resource
    ActivityService activityService;
    @Resource
    TeacherTeamMemberService teacherTeamMemberService;
    @Resource
    JwSemesterClassroomCourseService jwSemesterClassroomCourseService;
    @Resource
    TeacherAllocationRecordService teacherAllocationRecordService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    TeacherAppointRecordService teacherAppointRecordService;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    TeacherJwSpecialityMapper teacherJwSpecialityMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @PostMapping("page")
    public ApiResult page(@RequestBody TeacherInformationVo pageVo){
        if (pageVo.getLblx()!=null && pageVo.getLblx()==1){
            IPage<TeacherInformation> page = teacherInformationService.pageSzgl(pageVo);
            return  ApiResult.ok().data(page);
        }else {
            IPage<TeacherInformation> page = teacherInformationService.page(pageVo);
            return  ApiResult.ok().data(page);
        }

    }

    @PostMapping("page/jsc")
    public ApiResult pageJsc(@RequestBody TeacherInformationVo pageVo){
        IPage<TeacherInformation> page = teacherInformationService.pageJsc(pageVo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("get")
    public ApiResult get(@RequestBody TeacherInformationVo pageVo){
        TeacherInformation teacherInformation = teacherInformationService.get(pageVo);
        return  ApiResult.ok().data(teacherInformation);
    }
    @PostMapping("gjsfzcx")
    public ApiResult gjsfzcx(@RequestBody TeacherInformation pageVo){
        TeacherInformation teacherInformation = teacherInformationService.gjsfzcx(pageVo);
        return  ApiResult.ok().data(teacherInformation);
    }
    @PostMapping("add")
    public ApiResult add(@RequestBody TeacherInformation teacherInformation){
        teacherInformationService.add(teacherInformation);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody TeacherInformation teacherInformation){
        teacherInformationService.update(teacherInformation);
        return  ApiResult.ok();
    }
    @PostMapping("audit")
    public ApiResult audit(@RequestBody TeacherInformation teacherInformation){
        teacherInformationService.audit(teacherInformation);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody TeacherInformation teacherInformation){
        teacherInformationService.delete(teacherInformation);
        return  ApiResult.ok();
    }

    /**
     * 教师下的课程列表
     * @param vo
     * @return
     */
    @PostMapping("kcList")
    public ApiResult kcList(@RequestBody PageVo vo){
        IPage<JwCourse> page = teacherInformationService.kcList(vo);
        return  ApiResult.success(page);
    }


    /**
     *教师学管师查赛事
     * @param vo
     * @return
     */
    @PostMapping("ss")
    public ApiResult ss(@RequestBody PageVo vo){
        Page<Contest> page = new Page<>(vo.getPage(), vo.getSize());
        List<ActivityContestTeacher> list  = activityContestTeacherService.list(new QueryWrapper<ActivityContestTeacher>()
                    .in("contest_type", 0,1)
                    .eq("teacher_id", vo.getId()));
            if (list.size()>0){
                List<Long> collect = list.stream().map(ActivityContestTeacher::getContestId).collect(Collectors.toList());
                page = contestService.page(page, new QueryWrapper<Contest>().in("id", collect));
                for (Contest record : page.getRecords()) {
                    long contestId = studentRegistrationService.count(new QueryWrapper<StudentRegistration>().eq("contest_id", record.getId()));
                    record.setBmrs(contestId);
                    Organization byId = organizationMapper.selectById(record.getCreateUserId());
                    record.setOrganizationName(byId.getName());
                }
            }
        return ApiResult.success(page);
    }

    /**
     *教师学管师查活动
     * @param vo
     * @return
     */
    @PostMapping("hd")
    public ApiResult hd(@RequestBody PageVo vo){
        Page<Activity> page = new Page<>(vo.getPage(), vo.getSize());
        List<ActivityContestTeacher> list  = activityContestTeacherService.list(new QueryWrapper<ActivityContestTeacher>()
                .eq("contest_type", 2)
                .eq("teacher_id", vo.getId()));
        if (list.size()>0) {
                List<Long> collect = list.stream().map(ActivityContestTeacher::getActivityId).collect(Collectors.toList());
                page = activityService.page(page, new QueryWrapper<Activity>().in("id", collect));
            for (Activity record : page.getRecords()) {
                long contestId = studentRegistrationService.count(new QueryWrapper<StudentRegistration>().eq("activity_id", record.getId()));
                record.setBmrs(contestId);
                Organization byId = organizationMapper.selectById(record.getPositionId());
                record.setOrganizationName(byId.getName());
            }
        }
        return ApiResult.success(page);
    }
    /**
     *名师查教师
     * @param vo
     * @return
     */
    @PostMapping("cjs")
    public ApiResult cjs(@RequestBody TeacherInformationVo vo){
        List<TeacherInformation> teacherInformations = teacherTeamMemberService.list2(vo);
        Page<TeacherInformation> ipage = new Page<>(vo.getPage(), vo.getSize());
        ipage.setRecords(teacherInformations);
        for (int i=0;i<ipage.getRecords().size();i++) {
            ipage.getRecords().get(i).setId(ipage.getRecords().get(i).getTeacherId());
            QueryWrapper<TeacherTeamMember> queryWrapper1 = new QueryWrapper<>();
            queryWrapper1.eq("ms_id", ipage.getRecords().get(i).getId());
            queryWrapper1.eq("audit_state", 1);
            queryWrapper1.eq("ms_audit_state", 1);
            Long aLong = teacherTeamMemberService.count(queryWrapper1);
            ipage.getRecords().get(i).setQxjssl(aLong);
            ipage.getRecords().get(i).setJsSum(aLong);
            Long ss = activityContestTeacherService.count(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", ipage.getRecords().get(i).getId()).isNull("activity_id"));
            ipage.getRecords().get(i).setSsSum(ss);
            Long hd = activityContestTeacherService.count(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", ipage.getRecords().get(i).getId()).isNull("contest_id"));
            ipage.getRecords().get(i).setHdSum(hd);
            TeacherInformationVo vo1 = new TeacherInformationVo();
            vo1.setId(ipage.getRecords().get(i).getId());
            List<TeacherInformation> informations = teacherInformationService.list1(vo1);
            ipage.getRecords().get(i).setMsSum((long) informations.size());
            List<JwSemesterClassroomCourse> courses = jwSemesterClassroomCourseService.list(new QueryWrapper<JwSemesterClassroomCourse>()
                    .eq("teacher_id", ipage.getRecords().get(i).getId()).groupBy("semester_id","organization_id","course_id"));
            ipage.getRecords().get(i).setKcSum((long) courses.size());
            Organization organization = organizationMapper.selectById(ipage.getRecords().get(i).getOrganizationId());
            ipage.getRecords().get(i).setOrganizationName(organization.getName());
//            if (!Objects.isNull(vo.getType())) {
                PageVo vo2 = new PageVo();
                vo2.setId(ipage.getRecords().get(i).getId());
                List<TeacherAppointRecord> list = teacherAppointRecordService.list(vo2);
                ipage.getRecords().get(i).setZdSum((long)list.size());
//                if (vo.getType()==1){
//
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", ipage.getRecords().get(i).getId())
//                            .eq("teacher_type",1)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    ipage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else  if (vo.getType()==2){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", ipage.getRecords().get(i).getId())
//                            .eq("teacher_type",2)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    ipage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else {
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", ipage.getRecords().get(i).getId())
//                            .eq("teacher_type",3)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    ipage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }
//            }
        }
        return ApiResult.success(ipage);
    }
    /**
     *教师查名师
     * @param vo
     * @return
     */
    @PostMapping("cms")
    public ApiResult cms(@RequestBody TeacherInformationVo vo){
        List<TeacherInformation> teacherInformations = teacherTeamMemberService.list1(vo);
        Page<TeacherInformation> ipage = new Page<>(vo.getPage(), vo.getSize());
        ipage.setRecords(teacherInformations);
        for (int i=0;i<ipage.getRecords().size();i++) {
            ipage.getRecords().get(i).setId(ipage.getRecords().get(i).getTeacherId());
            QueryWrapper<TeacherTeamMember> queryWrapper1 = new QueryWrapper<>();
            queryWrapper1.eq("ms_id", ipage.getRecords().get(i).getId());
            queryWrapper1.eq("audit_state", 1);
            queryWrapper1.eq("ms_audit_state", 1);
            Long aLong = teacherTeamMemberService.count(queryWrapper1);
            ipage.getRecords().get(i).setQxjssl(aLong);
            ipage.getRecords().get(i).setJsSum(aLong);
            Long ss = activityContestTeacherService.count(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", ipage.getRecords().get(i).getId()).isNull("activity_id"));
            ipage.getRecords().get(i).setSsSum(ss);
            Long hd = activityContestTeacherService.count(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", ipage.getRecords().get(i).getId()).isNull("contest_id"));
            ipage.getRecords().get(i).setHdSum(hd);
            TeacherInformationVo vo1 = new TeacherInformationVo();
            vo1.setId(ipage.getRecords().get(i).getId());
            List<TeacherInformation> informations = teacherInformationService.list1(vo1);
            ipage.getRecords().get(i).setMsSum((long) informations.size());
            List<JwSemesterClassroomCourse> courses = jwSemesterClassroomCourseService.list(new QueryWrapper<JwSemesterClassroomCourse>()
                    .eq("teacher_id", ipage.getRecords().get(i).getId()).groupBy("course_id"));
            ipage.getRecords().get(i).setKcSum((long) courses.size());
//            if (!Objects.isNull(vo.getType())) {
                PageVo vo2 = new PageVo();
                vo2.setId(ipage.getRecords().get(i).getId());
                List<TeacherAppointRecord> list = teacherAppointRecordService.list(vo2);
                ipage.getRecords().get(i).setZdSum((long)list.size());
//                if (vo.getType()==1){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", ipage.getRecords().get(i).getId())
//                            .eq("teacher_type",1)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    ipage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else  if (vo.getType()==2){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", ipage.getRecords().get(i).getId())
//                            .eq("teacher_type",2)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    ipage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else {
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordService.list(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", ipage.getRecords().get(i).getId())
//                            .eq("teacher_type",3)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    ipage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }

            Long id = ipage.getRecords().get(i).getId();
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
            ipage.getRecords().get(i).setZgzc(zgzc);
            }


 //       }
        return ApiResult.success(ipage);
    }
}

