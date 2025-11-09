package com.yq.ms.controller.contestAndactivity;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.ActivityContestTeacher;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.service.contestAndactivity.ActivityContestTeacherService;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.organization.OrganizationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教师学管师关联赛事活动 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/activityContestTeacher")
public class ActivityContestTeacherController {

}

