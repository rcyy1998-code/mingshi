package com.yq.ms.mapper.dynamic;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.vo.DynamicInformationVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * <p>
 * 动态-动态信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface DynamicInformationMapper extends BaseMapper<DynamicInformation> {
    @Delete("DELETE FROM t_dynamic_information WHERE id=#{id}")
    Long sc(Long id);
    @Delete("DELETE FROM t_dynamic_address WHERE dynamic_id=#{id}")
    Long sc1(Long id);

    @Update("UPDATE t_dynamic_information SET zfcs=zfcs+1 WHERE id=#{id}")
    Long tjzfsl(Long id);
    @Update("UPDATE t_dynamic_information SET ckcs=ckcs+1 WHERE id=#{id}")
    Long tjcksl(Long id);


    List<DynamicInformation> cxsclb(Long userId);
}
