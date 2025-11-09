package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.jw.JwJwsj;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 教务-教委时间 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwJwsjMapper extends BaseMapper<JwJwsj> {

    @Update("UPDATE t_jw_jwsj SET zt=0 WHERE zt=1")
    Long updateZt();
}
