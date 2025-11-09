package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.Fraction;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.contestAndactivity.UpdateScore;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ContestResultService;
import com.yq.ms.service.contestAndactivity.FractionService;
import com.yq.ms.service.contestAndactivity.JudgesService;
import com.yq.ms.service.contestAndactivity.UpdateScoreService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 打分详情表（多次打分） 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/fraction")
public class FractionController {
    @Resource
    FractionService fractionService;
    @Resource
    JudgesService judgesService;
    @Resource
    ContestResultService contestResultService;
    @Resource
    UpdateScoreService updateScoreService;

    /**
     * 添加异常
     * @param vo
     * @return
     */
    @PostMapping("addAbnormal")
    public ApiResult addAbnormal(@RequestBody Fraction vo){
        fractionService.saveOrUpdate(vo);
        return ApiResult.success();
    }

    /**
     *  打分或者修改打分
     * @param vo
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody Fraction vo){
        User user = UserThreadLocal.get();
        vo.setUserId(user.getId());
        vo.setUserName(user.getWechatName());

        Fraction byId = fractionService.getById(vo.getId());
        if (!Objects.isNull(byId.getScore())&&!Objects.isNull(vo.getScore())){
            UpdateScore updateScore = new UpdateScore();
            updateScore.setBeforeScore(byId.getScore());
            updateScore.setAfterScore(vo.getScore());
            updateScore.setFractionId(vo.getId());
            updateScore.setUserId(user.getId());
            updateScoreService.saveOrUpdate(updateScore);
        }
        boolean b = fractionService.saveOrUpdate(vo);
        QueryWrapper fraquery =  new QueryWrapper<Fraction>();
        fraquery.eq("contest_form_id", byId.getContestFormId());
        fraquery.eq("contest_extend_id", byId.getContestExtendId());
        fraquery.eq("registration_group_id", byId.getRegistrationGroupId());
        if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
            fraquery.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());
        List<Fraction> fracti = fractionService.list(fraquery);
        boolean boo = false;
        for (Fraction fraction1 : fracti) {
            if (Objects.isNull(fraction1.getScore()))
                return ApiResult.success(b);
            else
                boo = true;
        }
        if (boo==true){
            ContestResult one = contestResultService.getOne(new QueryWrapper<ContestResult>()
                    .eq("contest_form_id", byId.getContestFormId())
                    .eq("contest_extend_id", byId.getContestExtendId()));

            QueryWrapper judgesquery =  new QueryWrapper<Judges>();
            judgesquery.eq("contest_extend_id", byId.getContestExtendId());
            judgesquery.eq("registration_group_id", byId.getRegistrationGroupId());
            if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
                judgesquery.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());

            Judges judges = judgesService.getOne(judgesquery);
            QueryWrapper<Fraction> wrapper = new QueryWrapper<>();
            wrapper.eq("contest_form_id", byId.getContestFormId());
            wrapper.eq("contest_extend_id", byId.getContestExtendId());
            wrapper.eq("registration_group_id", byId.getRegistrationGroupId());
            if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
                wrapper.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());
            BigDecimal sum;
            if (judges.getScoringMethodId()==1){
                List<Fraction> fractions = fractionService.list(wrapper);
                sum = new BigDecimal(0);
                for (Fraction fraction : fractions) {
                    BigDecimal bigDecimal =  fraction.getScore();
                    if (Objects.isNull(bigDecimal))
                        bigDecimal = new BigDecimal(0);
                    sum =  sum.add(bigDecimal);
                }
                BigDecimal decimal = sum.divide(new BigDecimal(fractions.size()), RoundingMode.CEILING).setScale(2, RoundingMode.HALF_UP);
                one.setTotalScore(decimal);
            }
            else if (judges.getScoringMethodId()==2){
                List<Fraction> fractions = fractionService.list(wrapper);
                sum = new BigDecimal(0);
                for (Fraction fraction : fractions) {
                    BigDecimal bigDecimal =  fraction.getScore();
                    if (Objects.isNull(bigDecimal))
                        bigDecimal = new BigDecimal(0);
                    sum =  sum.add(bigDecimal);
                }
                one.setTotalScore(sum);
            }
            else if(judges.getScoringMethodId()==3){
                sum = new BigDecimal(0);
                List<Fraction> fras;
                fras = fractionService.list(wrapper);
                Map<Long, List<Fraction>> groupedStudents = groupByClassName(fras);
                for (Map.Entry<Long, List<Fraction>> entry : groupedStudents.entrySet()) {
                    List<Fraction> collect = entry.getValue().stream().sorted(Comparator.comparing(Fraction::getScore)).collect(Collectors.toList());
                    for (Fraction fraction : collect) {
                        sum =  sum.add(fraction.getScore());
                    }
                    sum =  sum.subtract(collect.get(0).getScore());
                    sum =  sum.subtract(collect.get(collect.size()-1).getScore());
                }
                BigDecimal divide = new BigDecimal(fras.size()).divide(new BigDecimal(judges.getScoringMethodTime()), BigDecimal.ROUND_CEILING);
                BigDecimal multiply = new BigDecimal(2).multiply(divide);
                BigDecimal subtract = new BigDecimal(fras.size())
                        .subtract(multiply);
                BigDecimal bigDecimal = sum.divide(subtract,BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
                one.setTotalScore(bigDecimal);
//
//                for (int i=1;i<judges.getScoringMethodTime()+1;i++){
//                    wrapper.eq("times",i);
//                    wrapper.orderByAsc("score");
//                    fras = fractionService.list(wrapper);
////                    if (fractions.size()<3){
////                        for (Fraction fraction : fractions) {
////                            sum =  sum.add(fraction.getScore());
////                        }
////
////                    }else {
//                    for (int j=0;j<fras.size();j++) {
//                        if (j==0||j==fras.size()-1)
//                            continue;
//                        BigDecimal bigDecimal =  fras.get(j).getScore();
////                        if (Objects.isNull(bigDecimal))
////                            bigDecimal = new BigDecimal(0);
//                        sum =  sum.add(bigDecimal);
//                    }
////                    }
//                }
//
//                QueryWrapper fraquery1 =  new QueryWrapper<Fraction>();
//                fraquery1.eq("contest_form_id", byId.getContestFormId());
//                fraquery1.eq("contest_extend_id", byId.getContestExtendId());
//                fraquery1.eq("registration_group_id", byId.getRegistrationGroupId());
//                if (!Objects.isNull(byId.getRegistrationGroupTypeId()))
//                    fraquery1.eq("registration_group_type_id", byId.getRegistrationGroupTypeId());
//
//                fras = fractionService.list(fraquery1);
//                BigDecimal subtract = new BigDecimal(fras.size())
//                        .subtract(new BigDecimal(2 * judges.getScoringMethodTime()));
//                BigDecimal bigDecimal = sum.divide(subtract,BigDecimal.ROUND_CEILING).setScale(2, RoundingMode.HALF_UP);
//                one.setTotalScore(bigDecimal);
            }else if (judges.getScoringMethodId()==4){
                sum = new BigDecimal(0);
                List<Fraction> fras;

                fras = fractionService.list(wrapper);
                Map<Long, List<Fraction>> groupedStudents = groupByClassName(fras);
                for (Map.Entry<Long, List<Fraction>> entry : groupedStudents.entrySet()) {
                    List<Fraction> collect = entry.getValue().stream().sorted(Comparator.comparing(Fraction::getScore)).collect(Collectors.toList());
                    for (Fraction fraction : collect) {
                        sum =  sum.add(fraction.getScore());
                    }
                    sum =  sum.subtract(collect.get(0).getScore());
                    sum =  sum.subtract(collect.get(collect.size()-1).getScore());
                }
                one.setTotalScore(sum);

//                for (int i=1;i<judges.getScoringMethodTime()+1;i++) {
//                    wrapper.eq("times", i);
//                    wrapper.orderByAsc("score");
//                    fras = fractionService.list(wrapper);
////                    if (fractions.size()<3){
////                        for (Fraction fraction : fractions) {
////                            sum =  sum.add(fraction.getScore());
////                        }
////
////                    }else {
//                    for (int j=0;j<fras.size();j++) {
//                        if (j==0||j==fras.size()-1)
//                            continue;
//                        BigDecimal bigDecimal =  fras.get(j).getScore();
////                        if (Objects.isNull(bigDecimal))
////                            bigDecimal = new BigDecimal(0);
//                        sum =  sum.add(bigDecimal);
//                    }
//                }
//                one.setTotalScore(sum);
            }
            contestResultService.saveOrUpdate(one);
        }
        return ApiResult.success(b);
    }

    /**
     *
     * @param vo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody EventDynamicsModel vo){
        Map page =  fractionService.pages(vo);
        return ApiResult.success(page);
    }

    /**
     * 所有赛事的列表
     * @return
     */
    @PostMapping("pagesList")
    public ApiResult pagesList(){
        List<Judges> judges = fractionService.pagesList();
        return ApiResult.success(judges);
    }


    public Map<Long, List<Fraction>> groupByClassName(List<Fraction> students) {
        return students.stream()
                .collect(Collectors.groupingBy(Fraction::getUserId));
    }
}

