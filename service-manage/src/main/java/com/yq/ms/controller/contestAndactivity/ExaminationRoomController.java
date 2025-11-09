package com.yq.ms.controller.contestAndactivity;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.ExaminationRoom;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ExaminationRoomService;
import com.yq.ms.service.permission.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;

/**
 * <p>
 * 分组（考场） 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/examinationRoom")
public class ExaminationRoomController {
    @Resource
    ExaminationRoomService examinationRoomService;
    @Resource
    UserService userService;
    /**
     * 新增编辑
     * @param examinationRoom
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody ExaminationRoom examinationRoom){
        String str = examinationRoom.getIds().toString();
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        examinationRoom.setJudgeId(replace1);
        examinationRoomService.saveOrUpdate(examinationRoom);
        return ApiResult.success();
    }

    /**
     * 删除
     * @param examinationRoom
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody ExaminationRoom examinationRoom){
        boolean b = examinationRoomService.removeById(examinationRoom);
        return ApiResult.success(b);
    }

    /**
     * 分组详情
     * @param examinationRoom
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody ExaminationRoom examinationRoom){
        ExaminationRoom room = examinationRoomService.getById(examinationRoom);
        ArrayList<User> users = new ArrayList<>();
        for (String s : room.getJudgeId().split(",")) {
            User user = userService.getById(Long.valueOf(s));
            users.add(user);
        }
        room.setUsers(users);
        return ApiResult.success(room);
    }
}

