package com.yq.ms.service.contestAndactivity;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.entity.contestAndactivity.StudentRegistrationExtend;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 学生报名表-扩展表  暂存批量报名数据 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-11-14
 */
public interface StudentRegistrationExtendService extends IService<StudentRegistrationExtend> {

    void add(StudentRegistrationExtend studentRegistrationExtend) throws JsonProcessingException;

    StudentRegistrationExtend entryMessageDetail(EventDynamicsModel vo);

    void updateto(StudentRegistrationExtend studentRegistrationExtend) throws JsonProcessingException;
}
