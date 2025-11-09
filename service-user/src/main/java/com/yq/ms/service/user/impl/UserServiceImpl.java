package com.yq.ms.service.user.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.vo.UserVo;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.permission.RoleMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.permission.UserRoleMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.user.UserService;
import com.yq.ms.utils.JwtUtil;
import com.yq.ms.utils.MD5Util;
import com.yq.ms.utils.RedisUtil;
import com.yq.ms.utils.wechat.handler.MiniAppHandler;
import com.yq.ms.utils.wechat.model.MiniAppLoginInfoModel;
import com.yq.ms.utils.wechat.model.MiniAppLoginModel;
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
    RoleMapper roleMapper;
    @Resource
    UserRoleMapper userRoleMapper;
    @Resource
    private MiniAppHandler miniAppHandler;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    RedisUtil redisUtil;

    @Override
    public  Map<String,Object> wechatLogin(MiniAppLoginModel vo) {
        Map<String,Object> map=new HashMap<>();
        MiniAppLoginInfoModel miniAppLoginInfoModel = miniAppHandler.buildLoginInfo(vo);

        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("open_id",miniAppLoginInfoModel.getOpenId());
        User user = userMapper.selectOne(queryWrapper);

        if (user!=null){

            if (user.getState()==null || user.getState()==1){
                throw new MyException("该账户已经禁用");
            }

            QueryWrapper<User> wrapper=new QueryWrapper<>();
            wrapper.eq("phone",miniAppLoginInfoModel.getMobile());
            wrapper.eq("type",30);
            User u = userMapper.selectOne(wrapper);
            if (u!=null){
                String token = JwtUtil.createJWT(u.getId().toString(), JSON.toJSONString(u), 1000*3600 * 24*1000);
                map.put("token",token);
                if (u.getWechatName()==null){
                    map.put("hasUpdate","1");
                }else {
                    map.put("hasUpdate","0");
                }
                redisUtil.set(u.getId()+"-manage",token);
            }else {
                String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
                map.put("token",token);
                if (user.getWechatName()==null){
                    map.put("hasUpdate","1");
                }else {
                    map.put("hasUpdate","0");
                }
                redisUtil.set(user.getId()+"-manage",token);
            }
            map.put("user",u);
            return map;
        }
        user=new User();
        user.setUsername(miniAppLoginInfoModel.getMobile());
        user.setPassword(MD5Util.encode("123456"));
        user.setPhone(miniAppLoginInfoModel.getMobile());
        user.setOpenId(miniAppLoginInfoModel.getOpenId());
        user.setWechatName(vo.getNickname());
        user.setWechatHeadPortrait(vo.getAvatar());
        user.setType(30);
        user.setState(0);
        userMapper.insert(user);
        QueryWrapper<User> wrapper=new QueryWrapper<>();
        wrapper.eq("phone",miniAppLoginInfoModel.getMobile());
        wrapper.in("type",30);
        User u = userMapper.selectOne(wrapper);
        if (u!=null){
            String token = JwtUtil.createJWT(u.getId().toString(), JSON.toJSONString(u), 1000*3600 * 24*1000);
            map.put("token",token);
            redisUtil.set(u.getId()+"-manage",token);
        }else {
            String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
            map.put("token",token);
            redisUtil.set(user.getId()+"-manage",token);
        }
        map.put("hasUpdate","1");
        map.put("user",user);
        return map;
    }

    @Override
    public void update(MiniAppLoginModel model) {
        User user = userMapper.selectById(UserThreadLocal.get().getId());
        if (user!=null){
            user.setWechatName(model.getNickname());
            user.setWechatHeadPortrait(model.getWechatHeadPortrait());
            userMapper.updateById(user);
        }
    }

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
    public Map<String, Object> cut() {
        User user = UserThreadLocal.get();
        String phone = user.getPhone();
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("phone",phone);
        if (user.getType()==30){
            queryWrapper.in("type",20,21);
        }else {
            queryWrapper.eq("type",30);
        }
        user = userMapper.selectOne(queryWrapper);
        if (user==null){
            throw new MyException("切换身份失败,为查询到信息");
        }

        String token = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
        if (user.getType()==30){
            redisUtil.set(user.getId()+"-manage-applet",token);

        }else {

        }


        Map<String,Object> map=new HashMap<>();
        map.put("token",token);
        map.put("userinfo",user);
        return map;
    }

    @Override
    public Map<String, Object> isCut() {
        User user = UserThreadLocal.get();
        String phone = user.getPhone();
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("phone",phone);
        if (user.getType()==30){
            queryWrapper.in("type",20,21);
        }else {
            queryWrapper.eq("type",30);
        }
        User u = userMapper.selectOne(queryWrapper);
        Map<String,Object> map=new HashMap<>();
        if (u!=null){
            map.put("isCut",true);
        }else {
            map.put("isCut",false);
        }
        return map;
    }

    @Override
    public List<Map<String, Object>> kqhdsf() {
        List<Map<String, Object>> list=new ArrayList<>();
        User user = userMapper.selectById(UserThreadLocal.get().getId());
        String phone =user.getPhone();
        Map<String, Object> map1=new HashMap<>();
        map1.put("type",0);
        map1.put("name","用户");
        user.setTeacherId(null);
        String token1 = JwtUtil.createJWT(user.getId().toString(), JSON.toJSONString(user), 1000*3600 * 24*1000);
        map1.put("token",token1);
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


    //账号是否重复
    private boolean isExist(String username,Long id){
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("username",username);
        queryWrapper.in("type",10,11,20,21);
        if (id!=null){
            queryWrapper.notIn("id",id);
        }
        Long count = userMapper.selectCount(queryWrapper);
        if (count>0){
            return true;
        }
        return false;
    }
    //参数是否合法
    private boolean arguments(UserVo user){
        if (user.getUsername()==null || user.getPassword()==null ){
            return false;
        }
        if (user.getPassword().equals("") || user.getPassword().equals("")){
            return false;
        }
        if (user.getPhone().equals("") || user.getPhone().equals("")){
            return false;
        }
        return true;
    }
}
