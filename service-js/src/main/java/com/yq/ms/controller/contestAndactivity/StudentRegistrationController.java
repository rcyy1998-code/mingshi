package com.yq.ms.controller.contestAndactivity;

import cn.hutool.core.util.IdcardUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.ContestFormTeam;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ContestFormTeamService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * <p>
 * 学生报名表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/studentRegistration")
public class StudentRegistrationController {
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    ContestFormTeamService contestFormTeamService;
    /**
     * 上传文件批量报名参数个人
     * @return
     */
    @PostMapping("/add/excelToOne")
    public ApiResult addExcelToOne(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        Map models =  studentRegistrationService.addExcelToOne(file,request);
        return ApiResult.success(models);
    }


    /**
     * 上传文件批量报名参数团队
     * @return
     */
    @PostMapping("/add/excelToTeam")
    public ApiResult excelToTeam(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        Map models =  studentRegistrationService.excelToTeam(file,request);
        return ApiResult.success(models);
    }


    /**
     * 个人报名
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("save")
    public ApiResult save(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        Map map =  studentRegistrationService.add(studentRegistration);
        return  ApiResult.success(map);
    }


    /**
     * 成员加入团队然后报名
     * @param contestFormTeam
     * @return
     */
    @PostMapping("addTeams")
    public ApiResult addTeams(@RequestBody ContestFormTeam contestFormTeam) {
        User user = UserThreadLocal.get();
        QueryWrapper<ContestFormTeam> wrapper = new QueryWrapper<>();
        List<ContestFormTeam> contestFormTeams = contestFormTeamService.list(wrapper
                .eq("team_id", contestFormTeam.getTeamId()).orderByAsc("is_leader"));
        StudentRegistration id_card = studentRegistrationService.getOne(new QueryWrapper<StudentRegistration>()
                .eq("id_card", contestFormTeam.getIdCard())
                .eq("Contest_id",contestFormTeams.get(0).getContestId()));
        if (!Objects.isNull(id_card))
            throw new MyException("该学生已经报名该赛事！！！");
        ContestFormTeam one = contestFormTeamService.getOne(new QueryWrapper<ContestFormTeam>()
                .eq("id_card", contestFormTeam.getIdCard())
                .eq("Contest_id", contestFormTeams.get(0).getContestId()));
        if (!Objects.isNull(one))
            throw new MyException("该学生已经报名该赛事！！！");

        if (Objects.isNull(contestFormTeams.get(0).getLimitNum())&&contestFormTeams.size()==5)
            throw new MyException("报名人数已经到达上限！！！");
        if (!Objects.isNull(contestFormTeams.get(0).getLimitNum())&&contestFormTeams.size()==contestFormTeams.get(0).getLimitNum())
            throw new MyException("报名人数已经到达上限！！！");
        contestFormTeam.setIsLeader(2);
        contestFormTeam.setHasCancel(0);
        String birth = IdcardUtil.getBirth(contestFormTeam.getIdCard());
        contestFormTeam.setBirthday(birth);
        contestFormTeam.setContestFormId(contestFormTeams.get(0).getContestFormId());
        contestFormTeam.setCreateUserId(user.getId());
        contestFormTeam.setContestId(contestFormTeams.get(0).getContestId());
        contestFormTeamService.save(contestFormTeam);
        return  ApiResult.success();
    }


    /**
     *  上传作品，确认报名
     * @param studentRegistration
     * @return
     */
    @PostMapping("upload")
    public ApiResult upload(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        String str = objectMapper.writeValueAsString(studentRegistration.getWorks());
//        studentRegistration.setWorks(str);
        studentRegistration.setIsWorks(1);
        studentRegistration.setWorksExamine(0);
        studentRegistrationService.updateById(studentRegistration);
        return  ApiResult.success();
    }

    /**
     * 团队预报名
     * @param studentRegistration
     * @return
     */
    @PostMapping("teamForecast")
    public ApiResult teamForecast(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        studentRegistrationService.teamForecast(studentRegistration);
        return  ApiResult.success();
    }

    /**
     * 团队正式报名
     * @param studentRegistration
     * @return
     */
    @PostMapping("teamOfficialRegistration")
    public ApiResult teamOfficialRegistration(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        studentRegistrationService.teamOfficialRegistration(studentRegistration);
        return  ApiResult.success();
    }


    @PostMapping("myRegistration")
    public ApiResult myRegistration(@RequestBody StudentRegistration studentRegistration){
        return  ApiResult.success();
    }

    /**
     * 赛事报名表详情
     * @param contestResult
     * @return
     */
    @PostMapping("contest-registration-detail")
    public ApiResult contestRegistrationDetail(@RequestBody ContestResult contestResult){
        StudentRegistration one = studentRegistrationService.contestRegistrationDetail(contestResult.getContestFormId());
        return  ApiResult.success(one);
    }

    /**
     * 赛事报名表再次提交
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("updateOnce")
    public ApiResult updateOnce(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        studentRegistrationService.updateOnce(studentRegistration);
        return  ApiResult.success();
    }

    /**
     * 赛事立即付款
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("contestGetIt")
    public ApiResult getIt(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        Map map =  studentRegistrationService.getIt(studentRegistration);
        return  ApiResult.success(map);
    }

    /**
     * 活动立即付款
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("activityGetIt")
    public ApiResult activityGetIt(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        Map map =  studentRegistrationService.activityGetIt(studentRegistration);
        return  ApiResult.success(map);
    }

}

