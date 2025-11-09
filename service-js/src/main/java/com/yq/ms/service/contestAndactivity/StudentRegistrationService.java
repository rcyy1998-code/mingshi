package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 学生报名表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */

public interface StudentRegistrationService extends IService<StudentRegistration> {
    Map addExcelToOne(MultipartFile file, HttpServletRequest request) throws IOException;
    Map excelToTeam(MultipartFile file, HttpServletRequest request) throws IOException;

    StudentRegistration activityRegistrationDetail(Long contestFormId);

    void updateOnceActivity(StudentRegistration studentRegistration) throws JsonProcessingException;

    Map entryModel(StudentRegistration studentRegistration) throws JsonProcessingException;

    Map activityGetIt(StudentRegistration studentRegistration);

    Map getIt(StudentRegistration studentRegistration);

    void updateOnce(StudentRegistration studentRegistration) throws JsonProcessingException;

    StudentRegistration contestRegistrationDetail(Long contestFormId);

    void teamOfficialRegistration(StudentRegistration studentRegistration);

    void teamForecast(StudentRegistration studentRegistration) throws JsonProcessingException;

    Map add(StudentRegistration studentRegistration) throws JsonProcessingException;
}
