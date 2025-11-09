package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.dto.KcbmxxDto;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学员 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseUserMapper extends BaseMapper<JwSemesterCourseUser> {

    IPage<JwSemesterCourseUserDto> page(IPage<JwSemesterCourseUserDto> iPage,@Param("v") JwSemesterCourseUserVo vo);
    IPage<JwSemesterCourseUserDto> wodekecheng(IPage<JwSemesterCourseUserDto> iPage,@Param("v") JwSemesterCourseUserVo vo);
    JwSemesterCourseUserDto get(Long id);
    List<JwSemesterCourseUserDto> kcb(@Param("v") JwSemesterCourseUserVo vo);
    List<JwSemesterCourseUser> queryNowOrpast(@Param("model") EventDynamicsModel model);


    List<QdlbDto> qdxy(@Param("id") Long id,@Param("name") String name);
    List<QdlbDto> gqxy(@Param("id") Long id,@Param("name") String name);
    List<QdlbDto> gqjs(@Param("id") Long id,@Param("name") String name);
    List<QdlbDto> qjxy(@Param("id") Long id,@Param("name") String name);
    List<QdlbDto> qdlb(@Param("id") Long id,@Param("name") String name);


    IPage<KcbmxxDto> kcbmxx(IPage<KcbmxxDto> iPage, @Param("v") JwSemesterCourseUserVo vo);
    KcbmxxDto bmxq(Long id);
    @Delete("DELETE FROM t_jw_semester_course_user WHERE semester_id=#{id}")
    Long scBySemesterId(Long id);


}
