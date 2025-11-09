package com.yq.ms.service.user;

import com.yq.ms.entity.permission.User;
import com.yq.ms.utils.wechat.model.MiniAppLoginModel;
import com.baomidou.mybatisplus.extension.service.IService;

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

    /** 微信登录,返回token */
    Map<String,Object> wechatLogin(MiniAppLoginModel vo);

    void update(MiniAppLoginModel model);
    Map<String,Object> userInfo();

    /**
     * 切换身份
     * */
    Map<String, Object> cut();
    Map<String, Object> isCut();

    //查询可切换的身份
    List<Map<String,Object>> kqhdsf();
}
