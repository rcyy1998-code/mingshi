package com.yq.ms.service.user;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.permission.User;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
public interface UserService extends IService<User> {
    Map<String,Object> userInfo();

    //查询可切换的身份
    List<Map<String,Object>> kqhdsf();

}
