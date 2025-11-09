package com.yq.ms.mapper.teacher;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.vo.TeacherInformationVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 老师信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherInformationMapper extends BaseMapper<TeacherInformation> {

    @Delete("DELETE FROM t_teacher_information WHERE id=#{id}")
    Long sc(Long id);

    /**
     * 教师列表
     * */
    Page<TeacherInformation> jslb(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);

    /**
     * 审核列表（教师）
     * */
    IPage<TeacherInformation> shlb1(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);

    /**
     * 审核列表（名师）
     * */
    IPage<TeacherInformation> shlb2(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);
    /**
     * 审核列表（平台）
     * */
    IPage<TeacherInformation> shlb(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);

    /**
     * 解除列表（教师）
     * */
    IPage<TeacherInformation> ptjclb1(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);
    /**
     * 解除列表（名师）
     * */
    IPage<TeacherInformation> ptjclb2(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);

    List<TeacherInformation> cxsslb(Long userId);


    IPage<TeacherInformation> pageSzgl(IPage<TeacherInformation> iPage,@Param("v") TeacherInformationVo vo);


    @Update("UPDATE t_teacher_information SET scdlsj=#{date} where id=#{id}")
    Long xgdlsj(@Param("id") Long id,@Param("date") Date date);


    List<TeacherInformation> list1(@Param("v") TeacherInformationVo teacherInformationVo);
    List<TeacherInformation> list2(@Param("v") TeacherInformationVo teacherInformationVo);

    Long cxkcss(Long xgsId);
}
