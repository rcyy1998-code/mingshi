package com.yq.ms.mapper.jw;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSpeciality;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-大类专业 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface JwSpecialityMapper extends BaseMapper<JwSpeciality> {

    IPage<JwSpeciality> page(IPage<JwSpeciality> iPage,@Param("v") PageVo vo);
}
