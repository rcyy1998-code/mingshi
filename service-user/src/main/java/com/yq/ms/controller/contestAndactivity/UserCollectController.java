package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.entity.contestAndactivity.UserCollect;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.UserCollectService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

/**
 * <p>
 * 用户的收藏 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/userCollect")
public class UserCollectController {
    @Resource
    UserCollectService userCollectService;

    /**
     * 收藏/取消收藏
     * @param userCollect
     * @return
     */
    @PostMapping("saveOrUpdate")
    public ApiResult saveOrUpdate(@RequestBody UserCollect userCollect){
        boolean b;
        User user = UserThreadLocal.get();
        if (userCollect.getIsCollect()==1){
            userCollect.setUserId(user.getId());
            b= userCollectService.save(userCollect);
        }else
           b  = userCollectService.remove(new QueryWrapper<UserCollect>()
                    .eq("other_id",userCollect.getOtherId()).eq("user_id",user.getId()));
        return  ApiResult.success(b);
    }


    /**
     * 我的活动、赛事。动态
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("activityUserCollect")
    public ApiResult activityUserCollect(@RequestBody EventDynamicsModel eventDynamicsModel){
        Map map = userCollectService.activityUserCollect(eventDynamicsModel);
        return  ApiResult.success(map);
    }

    @PostMapping("cxsfsc")
    public ApiResult cxsfsc(@RequestBody UserCollect userCollect){
        Integer cxsfsc = userCollectService.cxsfsc(userCollect);
        return  ApiResult.success(cxsfsc);
    }

    @PostMapping("cxssl")
    public ApiResult cxssl(@RequestBody UserCollect userCollect){
        Long cxsfsc = userCollectService.cxssl(userCollect);
        return  ApiResult.success(cxsfsc);
    }
}

