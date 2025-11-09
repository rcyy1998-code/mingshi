package com.yq.ms.mapper.permission;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.dto.UserDto;
import com.yq.ms.entity.permission.vo.UserVo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
public interface UserMapper extends BaseMapper<User> {

    IPage<UserDto> page(IPage<UserDto> iPage, @Param("u") UserVo userVo);
    IPage<UserDto> pageJudge(IPage<UserDto> iPage, @Param("u") UserVo userVo);

    List<Long> byCompanyId(Long id);
    List<Long> cxzxIds();

    @Select("select * from  t_user where id=#{id}")
    User byId(@Param("id") Long id);
}
