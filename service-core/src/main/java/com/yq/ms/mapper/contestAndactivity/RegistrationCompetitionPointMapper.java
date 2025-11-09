package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * <p>
 * 报名赛点 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface RegistrationCompetitionPointMapper extends BaseMapper<RegistrationCompetitionPoint> {

    IPage<StudentRegistration> pageExamine(@Param("page")IPage<StudentRegistration> page,@Param("vo") EventDynamicsModel vo);

    IPage<StudentRegistration> pageExamineRefuse(@Param("page")IPage<StudentRegistration> page,@Param("vo")EventDynamicsModel vo);

    List<RegistrationCompetitionPoint> pointMessage(@Param("contestFormId")Long contestFormId,@Param("contestId")Long contestId);

    StudentRegistration application(@Param("contestFormId") Long contestFormId);
}
