package com.yq.ms;

import com.alibaba.fastjson.JSON;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest(classes = UserApplication.class)
public class UserApplicationTest {
    @Resource
    UserMapper userMapper;
    @Test
    void aa(){
        User u = userMapper.selectById(1836665803514576897L);
//        u.setTeacherId(1809042701846900737L);
        String token = JwtUtil.createJWT(u.getId().toString(), JSON.toJSONString(u), 1000*3600 * 24*1000);
        System.out.println(token);
    }

    @Test
    void aaa(){

    }

    @Test
    void b(){

    }

    public static void main(String[] args) {
    }
}
