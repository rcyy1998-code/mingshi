package com.yq.ms.service.user.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.user.UserService;
import com.yq.ms.utils.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Service
@Transactional
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Resource
    UserMapper userMapper;

    @Resource
    TeacherInformationMapper teacherInformationMapper;

    @Override
    public Map<String, Object> userInfo() {
        User user = userMapper.selectById(UserThreadLocal.get().getId());
        String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
        Map<String,Object> map=new HashMap<>();
        map.put("token",token);
        map.put("userinfo",user);
        return map;
    }

    @Override
    public List<Map<String, Object>> kqhdsf() {
        List<Map<String, Object>> list=new ArrayList<>();
        User user = userMapper.selectById(UserThreadLocal.get().getId());
        String phone =user.getPhone();
        Map<String, Object> map1=new HashMap<>();
//        map1.put("type",0);
//        map1.put("name","用户");
//        user.setTeacherId(null);
//        String token1 = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
//        map1.put("token",token1);
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",30);
        queryWrapper.eq("phone",phone);
        User user1 = userMapper.selectOne(queryWrapper);
        String token1 = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user1), 1000*3600 * 24*1000);
        map1.put("token",token1);
        map1.put("type",0);
        map1.put("name","用户");
        list.add(map1);

        //学管师
        QueryWrapper<TeacherInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("type",2);
        queryWrapper1.eq("phone",phone);
        queryWrapper1.eq("state",0);
        queryWrapper1.eq("newest",1);
        List<TeacherInformation> teacherInformations = teacherInformationMapper.selectList(queryWrapper1);
        if (teacherInformations.size()>0){
            TeacherInformation teacherInformation = teacherInformations.get(0);
            Map<String, Object> map=new HashMap<>();
            map.put("type",2);
            map.put("name","学管师");
            user.setTeacherId(teacherInformation.getId());
            String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
            map.put("token",token);
            list.add(map);
        }
        //学管师
        //教师
        QueryWrapper<TeacherInformation> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.in("type",1,3);
        queryWrapper2.eq("phone",phone);
        queryWrapper2.eq("state",0);
        queryWrapper2.eq("newest",1);
        List<TeacherInformation> teacherInformations2 = teacherInformationMapper.selectList(queryWrapper2);
        if (teacherInformations2.size()==1){
            TeacherInformation teacherInformation = teacherInformations2.get(0);
            Map<String, Object> map=new HashMap<>();
            if (teacherInformation.getType()==1){
                map.put("name","教师");
                map.put("type",4);
            }else {
                map.put("name","名师");
                map.put("type",3);
            }

            user.setTeacherId(teacherInformation.getId());
            String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
            map.put("token",token);
            list.add(map);
        }else  if (teacherInformations2.size()==2){
            TeacherInformation teacherInformation = teacherInformations2.get(0);
            Map<String, Object> map=new HashMap<>();
            if (teacherInformation.getType()==1){
                map.put("name","教师");
                map.put("type",4);
            }else {
                map.put("name","名师");
                map.put("type",3);
            }
            user.setTeacherId(teacherInformation.getId());
            String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
            map.put("token",token);
            list.add(map);

            teacherInformation = teacherInformations2.get(1);
            map=new HashMap<>();
            if (teacherInformation.getType()==1){
                map.put("name","教师");
                map.put("type",4);
            }else {
                map.put("name","名师");
                map.put("type",3);
            }
            user.setTeacherId(teacherInformation.getId());
            token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
            map.put("token",token);
            list.add(map);
        }
        //教师
        return list;
    }

}
