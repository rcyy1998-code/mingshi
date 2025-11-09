package com.yq.ms.controller.student;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.student.Student;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.service.jw.*;
import com.yq.ms.service.student.StudentService;
import com.yq.ms.vo.StudentVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 学生表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@RestController
@RequestMapping("/student")
public class StudentController {

    @Resource
    StudentService studentService;
    @Resource
    JwSemesterCourseService jwSemesterCourseService;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    JwSemesterCourseUserService jwSemesterCourseUserService;

    @Resource
    ContestService contestService;
    @Resource
    ActivityService activityService;
    @Resource
    JwCourseService jwCourseService;
    @Resource
    JwSpecialityService jwSpecialityService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    JwSemesterService jwSemesterService;
    @PostMapping("get")
    public ApiResult get(@RequestBody PageVo vo){
        Student student = studentService.get(vo.getId());
        return  ApiResult.ok().data(student);
    }

    @PostMapping("byUserMobile")
    public ApiResult byUserMobile(@RequestBody Student student){
        List<Student> students = studentService.byUserMobile(student.getMobile());
        return  ApiResult.ok().data(students);
    }
    @PostMapping("page")
    public ApiResult page(@RequestBody StudentVo vo){
        IPage<Student> page = studentService.page(vo);
        return  ApiResult.ok().data(page);
    }


    /**
     * 查询学员课程数量列表
     * @return
     */
    @PostMapping("cxkcsl")
    public ApiResult cxkcsl(@RequestBody PageVo vo){
        Page<JwCourse> page = new Page<>(vo.getPage(), vo.getSize());
        List<JwSemesterCourseUser> type = jwSemesterCourseUserService.list(new QueryWrapper<JwSemesterCourseUser>()
                .eq("student_id",vo.getId()).orderByDesc("id"));
        if (!type.isEmpty()){
            List<Long> collect = type.stream().map(JwSemesterCourseUser::getCourseId).collect(Collectors.toList());
            page = jwCourseService.page(page,new QueryWrapper<JwCourse>()
                    .in("id",collect).orderByDesc("id"));
            for (JwCourse record : page.getRecords()) {
                long count = jwSemesterCourseUserService.count(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", record.getId()));
                record.setBmrs(count);
                JwSpeciality byId = jwSpecialityService.getById(record.getZyId());
                JwSpeciality byId1 = jwSpecialityService.getById(record.getDlId());
                record.setDlName(byId1.getName());
                record.setZyName(byId.getName());
                List<JwSemesterCourse> list = jwSemesterCourseService.list(new QueryWrapper<JwSemesterCourse>().eq("course_id", record.getId())
                        .orderByDesc("create_time"));
                if (!list.isEmpty()){
                    JwSemester byId2 = jwSemesterService.getById(list.get(0).getSemesterId());
                    record.setSemesterId(byId2.getId());
                    record.setXqName(byId2.getName());
                }
                record.setCourseId(record.getDlId());
            }
        }

        return  ApiResult.success(page);
    }

    /**
     * 查询学员赛事数量列表
     * @return
     */
    @PostMapping("cxsssl")
    public ApiResult cxsssl(@RequestBody PageVo vo){
        Page<Contest> page = new Page<>(vo.getPage(), vo.getSize());
        List<StudentRegistration> stu_id = studentRegistrationService.list(new QueryWrapper<StudentRegistration>()
                .eq("stu_id", vo.getId()).isNull("activity_id"));
        if (!stu_id.isEmpty()){
            List<Long> collect = stu_id.stream().map(StudentRegistration::getContestId).collect(Collectors.toList());
            page = contestService.page(page,new QueryWrapper<Contest>()
                    .in("id",collect));
            for (Contest record : page.getRecords()) {
                long contestId = studentRegistrationService.count(new QueryWrapper<StudentRegistration>().eq("contest_id", record.getId()));
                record.setBmrs(contestId);
                Organization byId = organizationMapper.selectById(record.getCreateUserId());
                record.setOrganizationName(byId.getName());
            }
        }
        return  ApiResult.success(page);
    }

    /**
     * 查询学员活动数量列表
     * @return
     */
    @PostMapping("cxhdsl")
    public ApiResult cxhdsl(@RequestBody PageVo vo){
        Page<Activity> page = new Page<>(vo.getPage(), vo.getSize());
        List<StudentRegistration> stu_id = studentRegistrationService.list(new QueryWrapper<StudentRegistration>()
                .eq("stu_id", vo.getId()).isNotNull("activity_id"));
        if (!stu_id.isEmpty()){
            List<Long> collect = stu_id.stream().map(StudentRegistration::getActivityId).collect(Collectors.toList());
            page = activityService.page(page,new QueryWrapper<Activity>()
                    .in("id",collect));
            for (Activity record : page.getRecords()) {
                long contestId = studentRegistrationService.count(new QueryWrapper<StudentRegistration>().eq("activity_id", record.getId()));
                record.setBmrs(contestId);
                Organization byId = organizationMapper.selectById(record.getPositionId());
                record.setOrganizationName(byId.getName());
            }
        }
        return  ApiResult.success(page);
    }
}

