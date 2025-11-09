package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.ContestFormTeam;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.MyContestModel;
import com.yq.ms.entity.contestAndactivity.model.StudentToAreaAndGroup;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.RegistrationCompetitionPointService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.service.contestAndactivity.UserCollectService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 赛事表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/contest")
public class ContestController {
    @Resource
    ContestService contestService;
    @Resource
    UserCollectService userCollectService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;

    /**
     * 学管师赛事
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("xgscontest")
    public ApiResult xgscontest(@RequestBody EventDynamicsModel eventDynamicsModel){
        List<MyContestModel> models =  contestService.xgscontest(eventDynamicsModel);
        return ApiResult.success(models);
    }



    /**
     * 杯赛/联赛详情/基础信息
     * @param contest
     * @return
     */
    @PostMapping("detail")
    public ApiResult Detail(@RequestBody Contest contest){
        Contest cupDetail =  contestService.cupDetail(contest.getId());
        return ApiResult.success(cupDetail);
    }

    /**
     * 杯赛详情/报名参数
     * @param contest
     * @return
     */
    @PostMapping("cupDetail")
    public ApiResult cupDetails(@RequestBody Contest contest){
        ContestModel contestModel =  contestService.cupDetails(contest.getId());
        return ApiResult.success(contestModel);
    }

    /**
     * 联赛子分类赛事
     * @param contest
     * @return
     */
    @PostMapping("zfl")
    public ApiResult zfl(@RequestBody Contest contest){
        List<Contest> contests =  contestService.list(new QueryWrapper<Contest>()
                .eq("parent_id",contest.getId()));
        if (contests.size()>0){
            for (Contest contest1 : contests) {
                List<RegistrationCompetitionPoint> list = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", contest1.getId()).orderByAsc("create_time"));
                long begin = Long.parseLong(DateTimeUtil.getStrDateTime3(list.get(0).getBeginApplicationTime())
                        .replaceAll("-", ""));
                long over = Long.parseLong(DateTimeUtil.getStrDateTime3(list.get(0).getOverApplicationTime())
                        .replaceAll("-", ""));
                long now = Long.parseLong(DateTimeUtil.getStrDateTime3(new Date())
                        .replaceAll("-", ""));
                if (begin<=now&&over>=now)
                    contest1.setIsJoin(0);
                else
                    contest1.setIsJoin(1);
            }
        }
        return ApiResult.success(contests);
    }

    /**
     * 联赛详情/报名参数
     * @param contest
     * @return
     */
    @PostMapping("matchDetail")
    public ApiResult matchDetail(@RequestBody Contest contest){
        ContestModel contests =  contestService.matchDetail(contest.getId());
        return ApiResult.success(contests);
    }

    /**
     *杯赛，联赛列表
     * @param pageVo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<Contest> page =  contestService.selectpage(pageVo);
        return ApiResult.success(page);
    }

    /**
     * 联赛关联赛事
     * @param pageVo
     * @return
     */
    @PostMapping("pageConnection")
    public ApiResult pageConnection(@RequestBody PageVo pageVo){
        List<Contest> contests = contestService.list(new QueryWrapper<Contest>().eq("parent_id", pageVo.getId()));
        return ApiResult.success(contests);
    }

    /**
     * 我的赛事列表
     * @param pageVo
     * @return
     */
    @PostMapping("myPage")
    public ApiResult myPage(@RequestBody EventDynamicsModel pageVo){
        List<MyContestModel> page = contestService.myPage(pageVo);
        return ApiResult.success(page);
    }

    /**
     * 申请退费
     * @param studentRegistration
     * @return
     */
    @PostMapping("refund")
    public ApiResult refund(@RequestBody StudentRegistration studentRegistration){
        studentRegistration.setId(studentRegistration.getContestFormId());
        studentRegistration.setFeeExamine(2);
        studentRegistration.setApplyRefundDate(new Date());
        boolean b = studentRegistrationService.updateById(studentRegistration);
        return ApiResult.success(b);
    }

    /**
     * 判断学员所属赛区，组别，返回类别（如有）
     * @param student
     * @return
     */
    @PostMapping("student")
    public ApiResult student(@RequestBody StudentRegistration student){
        StudentToAreaAndGroup studentToAreaAndGroup = contestService.student(student);
        return ApiResult.success(studentToAreaAndGroup);
    }

    /**
     * 判断团队学生是否符合组别年龄限制
     * @param team
     * @return
     */
    @PostMapping("studentTeam")
    public ApiResult studentTeam(@RequestBody ContestFormTeam team){
        StudentToAreaAndGroup studentToAreaAndGroup = contestService.studentTeam(team);
        return ApiResult.success(studentToAreaAndGroup);
    }

    /**
     * 根据团队id查询报名表
     * @param team
     * @return
     */
    @PostMapping("studentTeamToForm")
    public ApiResult studentTeamToForm(@RequestBody ContestFormTeam team){
        StudentRegistration studentRegistration =  contestService.studentTeamToForm(team);
        return ApiResult.success(studentRegistration);
    }

}

