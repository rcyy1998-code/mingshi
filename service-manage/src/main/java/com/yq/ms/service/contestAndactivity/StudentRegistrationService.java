package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.BatchApplicationModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.vo.UserVo;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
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


    Map addExcels(MultipartFile file, EventDynamicsModel model) throws IOException;
    Map addExcel(MultipartFile file) throws IOException;

    StudentRegistration detailToRegistration(Long id);

    boolean refund(StudentRegistration studentRegistration);

    Map add(List<StudentRegistration> studentRegistration) throws JsonProcessingException;

    Map xyAdd(StudentRegistration studentRegistration) throws JsonProcessingException;

    void download(List<StudentRegistration> studentRegistration,HttpServletResponse response) throws Exception;

    void updateOnce(StudentRegistration studentRegistration) throws JsonProcessingException;

    IPage<StudentRegistration> cxsssybm(UserVo vo);

    IPage<StudentRegistration> cxhdsybm(UserVo vo);

    long contestSum(UserVo vo);

    Double contestbs(Long id, Integer i);
    Double activityToone(Long id, Integer i);
    Double contestls(Long id, Integer i);
    Double activityyear(Integer id, String i);
}
