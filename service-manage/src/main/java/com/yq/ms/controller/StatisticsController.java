package com.yq.ms.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.dto.KcbmxxDto;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.*;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.permission.vo.UserVo;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.service.jw.JwSemesterCourseUserService;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.utils.BeanCopyUtil;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.ExcelUtil;
import com.yq.ms.vo.JwCourseVo;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

/**
 * 大数据统计
 */
@Slf4j
@RestController
public class StatisticsController {
    @Resource
    ActivityService activityService;
    @Resource
    ContestService contestService;
    @Resource
    JwSemesterCourseUserService jwSemesterCourseUserService;
    @Resource
    JwSemesterCourseTimetableService jwSemesterCourseTimetableService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    OrderService orderService;
    /**
     * 活动统计
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("activityEvery")
    public ApiResult activityEvery(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<ActivityData> activityData = activityService.activityEvery(eventDynamicsModel.getActivityDate());
        return ApiResult.success(activityData);
    }

    /**
     * 某个活动每月报名数量
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("activityEveryDetail")
    public ApiResult activityEveryDetail(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<String> time = getTime(eventDynamicsModel.getActivityDate());
        List<ActivityData> activityData = activityService.activityEveryDetail(eventDynamicsModel.getId(),time);
        return ApiResult.success(activityData);
    }

    /**
     * 活动报名用户
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("activityEveryUser")
    public ApiResult activityEveryUser(@RequestBody EventDynamicsModel eventDynamicsModel){
        IPage<StudentRegistration> page = activityService.activityEveryUser(eventDynamicsModel);
        return ApiResult.success(page);
    }

    /**
     * 赛事统计
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("contestEvery")
    public ApiResult contestEvery(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<ActivityData> activityData = contestService.contestEvery(eventDynamicsModel);
        return ApiResult.success(activityData);
    }

    /**
     * 赛事报名情况
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("contestEveryDetail")
    public ApiResult contestEveryDetail(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<String> time = getTime(eventDynamicsModel.getActivityDate());
        List<ActivityData> activityData = contestService.contestEveryDetail(eventDynamicsModel,time);
        return ApiResult.success(activityData);
    }

    /**
     * 某个赛事报名学员
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("contestEveryUser")
    public ApiResult contestEveryUser(@RequestBody EventDynamicsModel eventDynamicsModel){
        IPage<StudentRegistration> page = contestService.contestEveryUser(eventDynamicsModel);
        return ApiResult.success(page);
    }

    /**
     * 课程大类报名情况
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("courseDL")
    public ApiResult courseDL(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwSpeciality> jwSpecialities = jwSemesterCourseUserService.courseDL(eventDynamicsModel.getId());
        return ApiResult.success(jwSpecialities);
    }

    /**
     * 课程专业报名情况
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("courseZY")
    public ApiResult courseZY(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwSpeciality> jwSpecialities = jwSemesterCourseUserService.courseZY(eventDynamicsModel);
        return ApiResult.success(jwSpecialities);
    }

    /**
     * 课程报名情况
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("courseKC")
    public ApiResult courseKC(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwCourse> courses =  jwSemesterCourseUserService.courseKC(eventDynamicsModel);
        return ApiResult.success(courses);
    }

    /**
     * 教师课程报名情况
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("courseTeacher")
    public ApiResult courseTeacher(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwCourse> courses = jwSemesterCourseTimetableService.courseTeacher(eventDynamicsModel);
        return ApiResult.success(courses);
    }

    /**
     * 课程报名用户/退费用户/续费用户详情-费用
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("courseUser")
    public ApiResult courseUser(@RequestBody EventDynamicsModel eventDynamicsModel){
        Page<JwSemesterCourseUser> jwSemesterCourseUsers= jwSemesterCourseUserService.courseUser(eventDynamicsModel);
        return ApiResult.success(jwSemesterCourseUsers);
    }

    private List<String> getTime(Date statisticsTime) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
        String str =  sdf.format(statisticsTime);

        int maxDay= DateTimeUtil.getMaxDayByYearMonth(Integer.parseInt(str.substring(0, 4)), Integer.parseInt(str.substring(5)));
        ArrayList<String> list = new ArrayList<>();
        for (int i= 0;i<maxDay;i++){
            LocalDate localDate = statisticsTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            // 2.日期相加减
            // 添加1天 and 转换为Date日期格式输出
            LocalDate addDayTime = localDate.plusDays(i);
            Date addDay = Date.from(addDayTime.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
            list.add(sdf2.format(addDay));
            System.out.println(sdf2.format(addDay));
        }
        return list;
    }

    /**
     * 大类
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("kqdl")
    public ApiResult kqdl(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwSpeciality> list = jwSemesterCourseUserService.kqdl(eventDynamicsModel);
        return ApiResult.success(list);
    }

    /**
     * 专业
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("kqzy")
    public ApiResult kqzy(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwSpeciality> list = jwSemesterCourseUserService.kqzy(eventDynamicsModel);
        return ApiResult.success(list);
    }

    /**
     * 课程
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("kqkc")
    public ApiResult kqkc(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<JwSpeciality> list = jwSemesterCourseUserService.kqkc(eventDynamicsModel);
        return ApiResult.success(list);
    }

    /**
     * 考勤-教师
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("kqjs")
    public ApiResult kqjs(@RequestBody EventDynamicsModel eventDynamicsModel){
        Page<KQTeacherToStudent> kqjs = jwSemesterCourseUserService.kqjs(eventDynamicsModel);
        return ApiResult.success(kqjs);
    }

    /**
     * 缺勤-教师
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("qqjs")
    public ApiResult qqjs(@RequestBody EventDynamicsModel eventDynamicsModel){
        Page<KQTeacherToStudent> kqjs = jwSemesterCourseUserService.qqjs(eventDynamicsModel);
        return ApiResult.success(kqjs);
    }

    /**
     * 考勤-学生
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("kqxy")
    public ApiResult kqxy(@RequestBody EventDynamicsModel eventDynamicsModel){
        Page<KQTeacherToStudent> kqjs = jwSemesterCourseUserService.kqxy(eventDynamicsModel);
        return ApiResult.success(kqjs);
    }

    /**
     * 缺勤-学生
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("qqxy")
    public ApiResult qqxy(@RequestBody EventDynamicsModel eventDynamicsModel){
        Page<KQTeacherToStudent> kqjs = jwSemesterCourseUserService.qqxy(eventDynamicsModel);
        return ApiResult.success(kqjs);
    }

    /**
     * 今日-周  月  学期
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("kqOrqq")
    public ApiResult kqOrqq(@RequestBody EventDynamicsModel eventDynamicsModel){
        Kqtj Kqtj = jwSemesterCourseUserService.kqOrqq(eventDynamicsModel);
        return ApiResult.success(Kqtj);
    }

    /**
     * 财务统计
     * @param vo
     * @return
     */
    @PostMapping("cwtj")
    public ApiResult cwtj(@RequestBody PageVo vo){
        Kqtj cwtj = jwSemesterCourseUserService.cwtj(vo);
        return ApiResult.success(cwtj);
    }

    /**
     * 产品统计
     * @param vo
     * @return
     */
    @PostMapping("cptj")
    public ApiResult cptj(@RequestBody PageVo vo){
        Kqtj cwtj = jwSemesterCourseUserService.cptj(vo);
        return ApiResult.success(cwtj);
    }

    /**
     * 查询所有赛事的报名记录
     * @param vo
     * @return
     */
    @PostMapping("cxsssybm")
    public ApiResult cxsssybm(@RequestBody UserVo vo){

        IPage<StudentRegistration> page  = studentRegistrationService.cxsssybm(vo);
        return ApiResult.success(page);
    }

    /**
     * 查询所有活动的报名记录
     * @param vo
     * @return
     */
    @PostMapping("cxhdsybm")
    public ApiResult cxhdsybm(@RequestBody UserVo vo){

        IPage<StudentRegistration> page  = studentRegistrationService.cxhdsybm(vo);
        return ApiResult.success(page);
    }

    /**
     * 赛事总
     * @param vo
     * @return
     */
    @PostMapping("contestSum")
    public ApiResult contestSum(@RequestBody UserVo vo){
        HashMap<String, Long> map = new HashMap<>();
        //studentRegistrationService.count()
        vo.setType(0);
        vo.setPayment(0);
        vo.setZfstate(0);
        long bs =  studentRegistrationService.contestSum(vo);
        map.put("bsz",bs);
        vo.setPayment(1);
        long ls =  studentRegistrationService.contestSum(vo);
        map.put("lsz",ls);
        map.put("zrs",ls+bs);
        return ApiResult.success(map);
    }

    /**
     * 杯赛收费
     * @param vo
     * @return
     */
    @PostMapping("contestbs")
    public ApiResult contestbs(@RequestBody UserVo vo){
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(vo.getId()))
            wrapper.eq("create_user_id",vo.getId());
        wrapper.eq("contest_type",0);
        wrapper.eq("examine",1);
        List<Contest> list = contestService.list(wrapper);
        List<JwCourseVo> sh = new ArrayList<>();

        for (int i = 0;i<list.size();i++){
            JwCourseVo jwCourseVo = new JwCourseVo();
            jwCourseVo.setName(list.get(i).getContestName());
            Double s1 =   studentRegistrationService.contestbs(list.get(i).getId(),null);
            if (Objects.isNull(s1))
                jwCourseVo.setYs(0.00);
            else
                jwCourseVo.setYs(s1);
            Double s2 =   studentRegistrationService.contestbs(list.get(i).getId(),1);
            if (Objects.isNull(s2))
                jwCourseVo.setSs(0.00);
            else
                jwCourseVo.setSs(s2);
            if (Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(0.00);
            else if (!Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(s1);
            else
                jwCourseVo.setLs(s1-s2);
            sh.add(jwCourseVo);
        }
        return ApiResult.success(sh);
    }

    /**
     * 联赛收费
     * @param vo
     * @return
     */
    @PostMapping("contestls")
    public ApiResult contestls(@RequestBody UserVo vo){
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(vo.getId()))
            wrapper.eq("create_user_id",vo.getId());
        wrapper.eq("contest_type",1);
        wrapper.eq("examine",1);
        wrapper.isNull("parent_id");
        List<Contest> list = contestService.list(wrapper);
        List<JwCourseVo> sh = new ArrayList<>();
        for (int i = 0;i<list.size();i++){
            JwCourseVo jwCourseVo = new JwCourseVo();
            jwCourseVo.setName(list.get(i).getContestName());
            Double s1 =   studentRegistrationService.contestls(list.get(i).getId(),null);
            if (Objects.isNull(s1))
                jwCourseVo.setYs(0.00);
            else
                jwCourseVo.setYs(s1);
            Double s2 =   studentRegistrationService.contestls(list.get(i).getId(),1);
            if (Objects.isNull(s2))
                jwCourseVo.setSs(0.00);
            else
                jwCourseVo.setSs(s2);
            if (Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(0.00);
            else if (!Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(s1);
            else
                jwCourseVo.setLs(s1-s2);
            sh.add(jwCourseVo);
        }
        return ApiResult.success(sh);
    }

    /**
     * 活动总
     * @param vo
     * @return
     */
    @PostMapping("activitSum")
    public ApiResult activitSum(@RequestBody UserVo vo){
        HashMap<String, Long> map = new HashMap<>();
        //studentRegistrationService.count()
        vo.setType(1);
        vo.setZfstate(1);
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份
        int currentYear = currentDate.getYear();
        vo.setCode(String.valueOf(currentYear));
        long jn =  studentRegistrationService.contestSum(vo);
        map.put("jn",jn);
        // 获取去年的年份
        int lastYear = currentYear - 1;
        vo.setCode(String.valueOf(lastYear));
        long qn =  studentRegistrationService.contestSum(vo);
        map.put("qn",qn);
        map.put("zrs",jn+qn);
        return ApiResult.success(map);
    }

    /**
     * 活动按月收费
     * @param vo
     * @return
     */
    @PostMapping("activitToMonth")
    public ApiResult activitToMonth(@RequestBody UserVo vo){
        List<JwCourseVo> sh = new ArrayList<>();
        for (int j = 1;j<13;j++){
            JwCourseVo jwCourseVo = new JwCourseVo();
            String s = null;
            if (j>9)
                s = vo.getLike()+"-"+j;
            else
                s = vo.getLike()+"-"+"0"+j;
            jwCourseVo.setName(s);
            Double s1 =   studentRegistrationService.activityyear(null,s);
            if (Objects.isNull(s1))
                jwCourseVo.setYs(0.00);
            else
                jwCourseVo.setYs(s1);
            Double s2 =   studentRegistrationService.activityyear(1,s);
            if (Objects.isNull(s2))
                jwCourseVo.setSs(0.00);
            else
                jwCourseVo.setSs(s2);

            if (Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(0.00);
            else if (!Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(s1);
            else
                jwCourseVo.setLs(s1-s2);
            sh.add(jwCourseVo);
        }
        return ApiResult.success(sh);
    }

    /**
     * 每个活动收费
     * @param vo
     * @return
     */
    @PostMapping("activitToOne")
    public ApiResult activitToOne(@RequestBody UserVo vo){
        QueryWrapper<Activity> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(vo.getId()))
            wrapper.eq("position_id",vo.getId());
        wrapper.eq("examine",1);
        List<Activity> list = activityService.list(wrapper);
        List<JwCourseVo> sh = new ArrayList<>();
        for (int j = 1;j<list.size();j++){
            JwCourseVo jwCourseVo = new JwCourseVo();
            jwCourseVo.setName(list.get(j).getActivityName());
            Double s1 =   studentRegistrationService.activityToone(list.get(j).getId(),null);
            if (Objects.isNull(s1))
                jwCourseVo.setYs(0.00);
            else
                jwCourseVo.setYs(s1);
            Double s2 =   studentRegistrationService.activityToone(list.get(j).getId(),1);
            if (Objects.isNull(s2))
                jwCourseVo.setSs(0.00);
            else
                jwCourseVo.setSs(s2);

            if (Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(0.00);
            else if (!Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(s1);
            else
                jwCourseVo.setLs(s1-s2);
            sh.add(jwCourseVo);
        }
        return ApiResult.success(sh);
    }

    /**
     * 其他商品和教辅商品
     * @param vo
     * @return
     */
    @PostMapping("spsum1")
    public ApiResult spsum1(@RequestBody UserVo vo){
        List<JwCourseVo> sh = new ArrayList<>();
        for (int j = 1;j<6;j++){
            JwCourseVo jwCourseVo = new JwCourseVo();
            if (j==1)
                jwCourseVo.setName("素养");
            if (j==2)
                jwCourseVo.setName("文化");
            if (j==3)
                jwCourseVo.setName("科技");
            if (j==4)
                jwCourseVo.setName("体育");
            if (j==5)
                jwCourseVo.setName("艺术");
            vo.setType(j);
            vo.setState(0);
            Double s1 =   orderService.spsum1(vo);
            if (Objects.isNull(s1))
                jwCourseVo.setYs(0.00);
            else
                jwCourseVo.setYs(s1);

            vo.setState(1);
            Double s2 = orderService.spsum1(vo);
            if (Objects.isNull(s2))
                jwCourseVo.setSs(0.00);
            else
                jwCourseVo.setSs(s2);

            if (Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(0.00);
            else if (!Objects.isNull(s1)&&Objects.isNull(s2))
                jwCourseVo.setLs(s1);
            else
                jwCourseVo.setLs(s1-s2);
            sh.add(jwCourseVo);
        }
        return ApiResult.success(sh);
    }

    /**
     *
     * @param vo
     * @return
     */
    @PostMapping("spsum")
    public ApiResult spsum(@RequestBody UserVo vo){
        long count = orderService.count(new QueryWrapper<Order>());

        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("pay_state",1);
        long count1 = orderService.count(wrapper);
        Map<String, Long> map = new HashMap<>();
        map.put("zrs",count);
        map.put("sjlrs",count1);
        map.put("lsrs",count-count1);
        return ApiResult.success(map);
    }

    /**
     * 赛事导出
     * @param vo
     */
    @PostMapping("ssdc")
    public void  ssdc(@RequestBody UserVo vo){
        IPage<StudentRegistration> page  = studentRegistrationService.cxsssybm(vo);
        List<StudentRegistrationSS> kcdcs = BeanCopyUtil.copyList(page.getRecords(), StudentRegistrationSS.class);
        ExcelUtil.doWrite("赛事导出","",StudentRegistrationSS.class,kcdcs);
    }
    /**
     * 活动导出
     * @param vo
     */
    @PostMapping("hddc")
    public void  hddc(@RequestBody UserVo vo){
        IPage<StudentRegistration> page  = studentRegistrationService.cxhdsybm(vo);
        List<StudentRegistrationHD> kcdcs = BeanCopyUtil.copyList(page.getRecords(), StudentRegistrationHD.class);
        ExcelUtil.doWrite("活动导出","",StudentRegistrationHD.class,kcdcs);
    }


}
