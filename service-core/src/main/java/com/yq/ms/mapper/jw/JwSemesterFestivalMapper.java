package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.entity.jw.JwSemesterFestival;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 教务-学期信息-节假日 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterFestivalMapper extends BaseMapper<JwSemesterFestival> {


    @Select("SELECT sf.* FROM t_jw_semester_festival sf LEFT JOIN t_jw_festival jf ON jf.id=sf.festival_id WHERE sf.is_delete=0 AND sf.semester_id=#{semesterId}")
    List<JwFestival> bySemesterId(Long semesterId);

    @Delete("DELETE FROM t_jw_semester_festival WHERE semester_id=#{id}")
    Long scBySemesterId(Long id);
}
