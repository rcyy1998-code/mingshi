package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.permission.vo.UserVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 学生报名表 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface StudentRegistrationMapper extends BaseMapper<StudentRegistration> {

    IPage<StudentRegistration> cxsssybm(@Param("page") IPage<StudentRegistration> page,@Param("vo") UserVo vo);
    IPage<StudentRegistration> cxhdsybm(@Param("page") IPage<StudentRegistration> page,@Param("vo") UserVo vo);

    long contestSum(@Param("vo") UserVo vo);
    Double contestbs(@Param("contestId") Long contestId,@Param("type") Integer type);
    Double activityToone(@Param("contestId") Long contestId,@Param("type") Integer type);

    Double contestls(@Param("contestId") Long contestId,@Param("type") Integer type);

    Double activityyear(@Param("type") Integer type,@Param("code")String code);
}
