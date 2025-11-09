package com.yq.ms.controller.contestAndactivity;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.StudentRegistrationExtend;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.StudentRegistrationExtendService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 学生报名表-扩展表  暂存批量报名数据 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-11-14
 */
@RestController
@RequestMapping("/studentRegistrationExtend")
public class StudentRegistrationExtendController {
    @Resource
    StudentRegistrationExtendService studentRegistrationExtendService;
    /**
     * 暂存
     * @param
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("save")
    public ApiResult save(@RequestBody StudentRegistrationExtend StudentRegistrationExtend) throws JsonProcessingException {
        studentRegistrationExtendService.add(StudentRegistrationExtend);
        return  ApiResult.success();
    }

    /**
     * 报名详情
     * @param vo
     * @return
     */
    @PostMapping("entryMessageDetail")
    public ApiResult entryMessageDetail(@RequestBody EventDynamicsModel vo){
        StudentRegistrationExtend studentRegistration=  studentRegistrationExtendService.entryMessageDetail(vo);
        return ApiResult.success(studentRegistration);
    }

    /**
     * 修改
     * @param
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("update")
    public ApiResult update(@RequestBody StudentRegistrationExtend StudentRegistrationExtend) throws JsonProcessingException {
        studentRegistrationExtendService.updateto(StudentRegistrationExtend);
        return  ApiResult.success();
    }

}

