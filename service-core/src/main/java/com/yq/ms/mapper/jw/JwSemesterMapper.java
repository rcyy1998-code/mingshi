package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemester;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-学期信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterMapper extends BaseMapper<JwSemester> {

    IPage<JwSemester> page(IPage<JwSemester> iPage,@Param("v") PageVo pageVo);

    @Delete("DELETE FROM t_jw_semester WHERE id=#{id}")
    Long deleteById(Long id);
}
