package com.yq.ms.mapper.permission;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.permission.UserRole;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
public interface UserRoleMapper extends BaseMapper<UserRole> {

    @Delete("DELETE FROM t_user_role WHERE user_id=#{userId}")
    void deleteByUserId(@Param("userId") Long userId);
}
