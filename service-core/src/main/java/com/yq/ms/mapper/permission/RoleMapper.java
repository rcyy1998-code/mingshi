package com.yq.ms.mapper.permission;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.permission.Role;
import com.yq.ms.entity.permission.dto.RoleDto;
import com.yq.ms.entity.permission.vo.RoleVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 角色 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
public interface RoleMapper extends BaseMapper<Role> {


    IPage<RoleDto> pageAndUserNumber(IPage<RoleDto> iPage, @Param("p") RoleVo pageVo);


}
