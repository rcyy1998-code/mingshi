package com.yq.ms.service.jw.impl;
import com.alibaba.druid.sql.visitor.functions.If;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.KQTeacherToStudent;
import com.yq.ms.entity.contestAndactivity.model.Kqtj;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.dto.KcbmxxDto;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderDetails;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;

import com.yq.ms.mapper.jw.*;

import com.yq.ms.mapper.basics.UserAddressMapper;
import com.yq.ms.mapper.commodity.CommodityInformationMapper;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.mapper.order.OrderDetailsMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.jw.JwSemesterCourseUserService;
import com.yq.ms.service.wx.WxService;
import com.yq.ms.utils.BeanCopyUtil;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.OrderNoUtil;
import com.yq.ms.utils.wx.*;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import com.yq.ms.vo.OrderDetailsVo;
import com.yq.ms.vo.OrderVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 教务-大类专业 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class JwSemesterCourseUserServiceImpl extends ServiceImpl<JwSemesterCourseUserMapper, JwSemesterCourseUser> implements JwSemesterCourseUserService {

    @Value("${notify.url}")
    private String url;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwSemesterMapper jwSemesterMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    OrderMapper orderMapper;
    @Resource
    StudentMapper studentMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwSemesterCourseUserQdMapper jwSemesterCourseUserQdMapper;
    @Resource
    JwSemesterCourseUserQjMapper jwSemesterCourseUserQjMapper;
    @Resource
    JwSemesterCourseTeacherQdMapper jwSemesterCourseTeacherQdMapper;

    @Resource
    UserAddressMapper userAddressMapper;
    @Resource
    CommodityInformationMapper commodityInformationMapper;
    @Resource
    OrderDetailsMapper orderDetailsMapper;
    @Resource
    CommoditySpecificationsMapper commoditySpecificationsMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;

    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMpper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    WxService wxService;
    @Resource
    JwSemesterCourseKctkXqMapper jwSemesterCourseKctkXqMapper;
    @Resource
    UserMapper userMapper;
    @Override
    public List<JwSpeciality> courseDL(Long id) {
        //所选学期里付费的学员
        List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                .eq("semester_id", id).eq("state",1));
        //所选学期
        JwSemester jwSemester = jwSemesterMapper.selectById(id);
        //所选学期之前的学期
        List<JwSemester> skjsrq = jwSemesterMapper.selectList(new QueryWrapper<JwSemester>().lt("skjsrq", jwSemester.getSkksrq()));
        List<JwSpeciality> jwSpecialities = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                .eq("parent_id", 0).orderByAsc("id"));
        if (skjsrq.isEmpty()){
            List<JwSpeciality> jwSpecialitiesCope = BeanCopyUtil.copyList(jwSpecialities, JwSpeciality.class);
            for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                jwSpecialitiesCope.get((int)(jwCourse.getDlId()-1)).getJwSemesterCourseUsers().add(jwSemesterCourseUser);

                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setAddNumber(jwSpecialities.get((int) (jwCourse.getDlId() - 1)).getAddNumber() + 1);
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setAddFee(jwSpecialities.get((int) (jwCourse.getDlId() - 1)).getAddFee().add(order.getPayCash()));
                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setRenewNumber(0);

                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setRenewFee(new BigDecimal(0));
                }
            for (JwSpeciality jwSpeciality : jwSpecialitiesCope) {
                List<JwSpeciality> parent_id = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                        .eq("parent_id", jwSpeciality.getId()));
                List<Long> collect1 = parent_id.stream().map(JwSpeciality::getId).collect(Collectors.toList());
                BigDecimal sum =    new BigDecimal(0);

                BigDecimal j =    new BigDecimal(0);
                for (JwSemesterCourseUser jwSemesterCourseUser : jwSpeciality.getJwSemesterCourseUsers()) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    j = j.add(order.getPayCash());
                }
                jwSpecialities.get((int)(jwSpeciality.getId()-1)).setLoseNumber(0);
                jwSpecialities.get((int)(jwSpeciality.getId()-1)).setLoseFee(new BigDecimal(0));
            }
        } else {
            //所选学期之前的学期id
            List<Long> collect = skjsrq.stream().map(JwSemester::getId).collect(Collectors.toList());

            List<JwSpeciality> jwSpecialitiesCope = BeanCopyUtil.copyList(jwSpecialities, JwSpeciality.class);
            for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                jwSpecialitiesCope.get((int) (jwCourse.getDlId() - 1)).getJwSemesterCourseUsers().add(jwSemesterCourseUser);
                Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("student_id", jwSemesterCourseUser.getStudentId()).eq("state", 1)
                        .in("semester_id", collect));
                if (aLong == 0) {
                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setAddNumber(jwSpecialities.get((int) (jwCourse.getDlId() - 1)).getAddNumber() + 1);
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setAddFee(jwSpecialities.get((int) (jwCourse.getDlId() - 1)).getAddFee().add(order.getPayCash()));
                } else {
                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setRenewNumber(jwSpecialities.get((int) (jwCourse.getDlId() - 1)).getRenewNumber() + 1);
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    jwSpecialities.get((int) (jwCourse.getDlId() - 1)).setAddFee(jwSpecialities.get((int) (jwCourse.getDlId() - 1)).getAddFee().add(order.getPayCash()));
                }
            }

            for (JwSpeciality jwSpeciality : jwSpecialitiesCope) {
                List<JwSpeciality> parent_id = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                        .eq("parent_id", jwSpeciality.getId()));
                List<Long> collect1 = parent_id.stream().map(JwSpeciality::getId).collect(Collectors.toList());
                Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("state", 1)
                        .in("semester_id", collect).in("course_id", collect1));
                List<JwSemesterCourseUser> list = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("state", 1)
                        .in("semester_id", collect).in("course_id", collect1));
                BigDecimal sum = new BigDecimal(0);
                for (JwSemesterCourseUser jwSemesterCourseUser : list) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    sum = sum.add(order.getPayCash());
                }
                BigDecimal j = new BigDecimal(0);
                for (JwSemesterCourseUser jwSemesterCourseUser : jwSpeciality.getJwSemesterCourseUsers()) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    j = j.add(order.getPayCash());
                }
                jwSpecialities.get((int) (jwSpeciality.getId() - 1)).setLoseNumber((int) (aLong - jwSpeciality.getJwSemesterCourseUsers().size()));
                jwSpecialities.get((int) (jwSpeciality.getId() - 1)).setLoseFee(sum.subtract(j));
            }
        }
        return  jwSpecialities;
    }

    @Override
    public List<JwSpeciality> courseZY(EventDynamicsModel eventDynamicsModel) {
        //所选学期
        JwSemester jwSemester = jwSemesterMapper.selectById(eventDynamicsModel.getId());
        //大类下的专业
        List<JwSpeciality> jwSpecialities = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                .eq("parent_id", eventDynamicsModel.getParentId()));
        //所选之前学期
        List<JwSemester> skjsrq = jwSemesterMapper.selectList(new QueryWrapper<JwSemester>().lt("skjsrq", jwSemester.getSkksrq()));
        if (skjsrq.isEmpty()){
            //所选学期之前的学期id
            List<JwSpeciality> copy = BeanCopyUtil.copyList(jwSpecialities, JwSpeciality.class);
            for (JwSpeciality jwSpeciality : jwSpecialities) {
                BigDecimal sum = new BigDecimal(0);
                BigDecimal j = new BigDecimal(0);
                BigDecimal past = new BigDecimal(0);
                BigDecimal now = new BigDecimal(0);
                List<Long> longs = new ArrayList<>();
                longs.add(eventDynamicsModel.getId());
                eventDynamicsModel.setZyId(jwSpeciality.getId());
                eventDynamicsModel.setType(1);
                eventDynamicsModel.setSemesterIds(longs);
                List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.queryNowOrpast(eventDynamicsModel);
                eventDynamicsModel.setType(2);

                jwSpeciality.setLoseNumber(0);

                for (JwSemesterCourseUser jwSemesterUser : jwSemesterCourseUsers) {
                    Order order = orderMapper.selectById(jwSemesterUser.getOrderId());
                    now = now.add(order.getPayCash());
                }
                jwSpeciality.setLoseFee(new BigDecimal(0));
                for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                        jwSpeciality.setAddNumber(jwSpeciality.getAddNumber() + 1);
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        sum = sum.add(order.getPayCash());
                        jwSpeciality.setRenewNumber(0);
                }
                jwSpeciality.setAddFee(sum);
                jwSpeciality.setRenewFee(new BigDecimal(0));
            }


        }else {
            //所选学期之前的学期id
            List<Long> collect = skjsrq.stream().map(JwSemester::getId).collect(Collectors.toList());
            List<JwSpeciality> copy = BeanCopyUtil.copyList(jwSpecialities, JwSpeciality.class);
            for (JwSpeciality jwSpeciality : jwSpecialities) {
                BigDecimal sum = new BigDecimal(0);
                BigDecimal j = new BigDecimal(0);
                BigDecimal past = new BigDecimal(0);
                BigDecimal now = new BigDecimal(0);

                eventDynamicsModel.setZyId(jwSpeciality.getId());
                eventDynamicsModel.setType(1);
                List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.queryNowOrpast(eventDynamicsModel);
                eventDynamicsModel.setType(2);
                eventDynamicsModel.setSemesterIds(collect);
                List<JwSemesterCourseUser> jwSemesterUsers = jwSemesterCourseUserMapper.queryNowOrpast(eventDynamicsModel);
                jwSpeciality.setLoseNumber(jwSemesterUsers.size() - jwSemesterCourseUsers.size());

                for (JwSemesterCourseUser jwSemesterUser : jwSemesterUsers) {
                    Order order = orderMapper.selectById(jwSemesterUser.getOrderId());
                    past = past.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterUser : jwSemesterCourseUsers) {
                    Order order = orderMapper.selectById(jwSemesterUser.getOrderId());
                    now = now.add(order.getPayCash());
                }
                jwSpeciality.setLoseFee(past.subtract(now));


                for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                    Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                            .eq("student_id", jwSemesterCourseUser.getStudentId()).eq("state", 1)
                            .in("semester_id", collect));
                    if (aLong == 0) {
                        jwSpeciality.setAddNumber(jwSpeciality.getAddNumber() + 1);
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        sum = sum.add(order.getPayCash());
                    } else {
                        jwSpeciality.setRenewNumber(jwSpeciality.getRenewNumber() + 1);
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        j = j.add(order.getPayCash());
                    }
                }
                jwSpeciality.setAddFee(sum);
                jwSpeciality.setRenewFee(j);
            }
        }
        return jwSpecialities;
    }

    @Override
    public List<JwCourse> courseKC(EventDynamicsModel eventDynamicsModel) {
        //所选学期
        JwSemester jwSemester = jwSemesterMapper.selectById(eventDynamicsModel.getId());
        //所选之前学期
        List<JwSemester> skjsrq = jwSemesterMapper.selectList(new QueryWrapper<JwSemester>().lt("skjsrq", jwSemester.getSkksrq()));
        List<JwCourse> courses = jwCourseMapper.selectList(new QueryWrapper<JwCourse>()
                .eq("dl_id", eventDynamicsModel.getParentId())
                .eq("zy_id", eventDynamicsModel.getZyId()));
        if (skjsrq.isEmpty()){

            for (JwCourse cours : courses) {
                BigDecimal sum = new BigDecimal(0);
                BigDecimal j = new BigDecimal(0);
                BigDecimal past = new BigDecimal(0);
                BigDecimal now = new BigDecimal(0);
                List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", cours.getId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 1));

                cours.setLoseNumber(0);

                for (JwSemesterCourseUser jwSemesterUser : jwSemesterCourseUsers) {
                    Order order = orderMapper.selectById(jwSemesterUser.getOrderId());
                    now = now.add(order.getPayCash());
                }
                cours.setLoseFee(new BigDecimal(0));

                for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {

                        cours.setAddNumber(cours.getAddNumber() + 1);
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        sum = sum.add(order.getPayCash());
                        cours.setRenewNumber(0);

                }
                cours.setAddFee(sum);
                cours.setRenewFee(new BigDecimal(0));
            }
        }else {

            //所选学期之前的学期id
            List<Long> collect = skjsrq.stream().map(JwSemester::getId).collect(Collectors.toList());
            for (JwCourse cours : courses) {
                BigDecimal sum = new BigDecimal(0);
                BigDecimal j = new BigDecimal(0);
                BigDecimal past = new BigDecimal(0);
                BigDecimal now = new BigDecimal(0);
                List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", cours.getId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 1));
                List<JwSemesterCourseUser> jwSemesterCourseUsersPast = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", cours.getId()).in("semester_id", collect)
                        .eq("state", 1));
                cours.setLoseNumber(jwSemesterCourseUsersPast.size() - jwSemesterCourseUsers.size());
                for (JwSemesterCourseUser jwSemesterUser : jwSemesterCourseUsersPast) {
                    Order order = orderMapper.selectById(jwSemesterUser.getOrderId());
                    past = past.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterUser : jwSemesterCourseUsers) {
                    Order order = orderMapper.selectById(jwSemesterUser.getOrderId());
                    now = now.add(order.getPayCash());
                }
                cours.setLoseFee(past.subtract(now));

                for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                    Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                            .eq("student_id", jwSemesterCourseUser.getStudentId()).eq("state", 1)
                            .in("semester_id", collect));
                    if (aLong == 0) {
                        cours.setAddNumber(cours.getAddNumber() + 1);
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        sum = sum.add(order.getPayCash());
                    } else {
                        cours.setRenewNumber(cours.getRenewNumber() + 1);
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        j = j.add(order.getPayCash());
                    }
                }
                cours.setAddFee(sum);
                cours.setRenewFee(j);
            }
        }
        return courses;
    }

    @Override
    public Page<JwSemesterCourseUser> courseUser(EventDynamicsModel eventDynamicsModel) {
        Page<JwSemesterCourseUser> page = new Page<>(eventDynamicsModel.getPage(), eventDynamicsModel.getSize());
        //所选学期
        JwSemester jwSemester = jwSemesterMapper.selectById(eventDynamicsModel.getId());
        //所选之前学期
        List<JwSemester> skjsrq = jwSemesterMapper.selectList(new QueryWrapper<JwSemester>().lt("skjsrq", jwSemester.getSkksrq()));
        //List<JwSemesterCourseUser> jwSemesterCourseUsers = new ArrayList<>();
        if (skjsrq.isEmpty()){

            if (eventDynamicsModel.getType() == 0) {
                page = jwSemesterCourseUserMapper.selectPage(page,new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", eventDynamicsModel.getCourseId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 1));

//                jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
//                        .eq("course_id", eventDynamicsModel.getCourseId()).eq("semester_id", eventDynamicsModel.getId())
//                        .eq("state", 1));
                if (!page.getRecords().isEmpty()) {
                    for (JwSemesterCourseUser jwSemesterCourseUser : page.getRecords()) {
                        JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                        jwSemesterCourseUser.setCourseName(jwCourse.getName());
                        jwSemesterCourseUser.setSemesterName(jwSemester.getName());
                        JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(jwCourse.getDlId());
                        jwSemesterCourseUser.setDLName(jwSpeciality.getName());
                        JwSpeciality zy = jwSpecialityMapper.selectById(jwCourse.getZyId());
                        jwSemesterCourseUser.setZYName(zy.getName());
                        JwSpeciality bx = jwSpecialityMapper.selectById(jwCourse.getBxId());
                        jwSemesterCourseUser.setBXName(bx.getName());
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        jwSemesterCourseUser.setFee(order.getPayCash());
                        Student student = studentMapper.selectById(jwSemesterCourseUser.getStudentId());
                        jwSemesterCourseUser.setStuName(student.getUsername());
                        jwSemesterCourseUser.setPhone(student.getMobile());

                    }
                }
            } else if (eventDynamicsModel.getType() == 1) {
                page = jwSemesterCourseUserMapper.selectPage(page,new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", eventDynamicsModel.getCourseId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 2));
                if (!page.getRecords().isEmpty()) {
                    for (JwSemesterCourseUser jwSemesterCourseUser : page.getRecords()) {
                        JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                        jwSemesterCourseUser.setCourseName(jwCourse.getName());
                        jwSemesterCourseUser.setSemesterName(jwSemester.getName());
                        JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(jwCourse.getDlId());
                        jwSemesterCourseUser.setDLName(jwSpeciality.getName());
                        JwSpeciality zy = jwSpecialityMapper.selectById(jwCourse.getZyId());
                        jwSemesterCourseUser.setZYName(zy.getName());
                        JwSpeciality bx = jwSpecialityMapper.selectById(jwCourse.getBxId());
                        jwSemesterCourseUser.setBXName(bx.getName());
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        jwSemesterCourseUser.setFee(order.getPayCash());
                        Student student = studentMapper.selectById(jwSemesterCourseUser.getStudentId());
                        jwSemesterCourseUser.setStuName(student.getUsername());
                        jwSemesterCourseUser.setPhone(student.getMobile());

                    }
                }

            } else {

            }
        }else {
            //所选学期之前的学期id
            List<Long> collect = skjsrq.stream().map(JwSemester::getId).collect(Collectors.toList());

            if (eventDynamicsModel.getType() == 0) {
                page = jwSemesterCourseUserMapper.selectPage(page,new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", eventDynamicsModel.getCourseId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 1));
                if (!page.getRecords().isEmpty()) {
                    for (JwSemesterCourseUser jwSemesterCourseUser : page.getRecords()) {
                        JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                        jwSemesterCourseUser.setCourseName(jwCourse.getName());
                        jwSemesterCourseUser.setSemesterName(jwSemester.getName());
                        JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(jwCourse.getDlId());
                        jwSemesterCourseUser.setDLName(jwSpeciality.getName());
                        JwSpeciality zy = jwSpecialityMapper.selectById(jwCourse.getZyId());
                        jwSemesterCourseUser.setZYName(zy.getName());
                        JwSpeciality bx = jwSpecialityMapper.selectById(jwCourse.getBxId());
                        jwSemesterCourseUser.setBXName(bx.getName());
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        jwSemesterCourseUser.setFee(order.getPayCash());
                        Student student = studentMapper.selectById(jwSemesterCourseUser.getStudentId());
                        jwSemesterCourseUser.setStuName(student.getUsername());
                        jwSemesterCourseUser.setPhone(student.getMobile());

                    }
                }
            } else if (eventDynamicsModel.getType() == 1) {
                page = jwSemesterCourseUserMapper.selectPage(page,new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", eventDynamicsModel.getCourseId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 2));
                if (!page.getRecords().isEmpty()) {
                    for (JwSemesterCourseUser jwSemesterCourseUser : page.getRecords()) {
                        JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                        jwSemesterCourseUser.setCourseName(jwCourse.getName());
                        jwSemesterCourseUser.setSemesterName(jwSemester.getName());
                        JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(jwCourse.getDlId());
                        jwSemesterCourseUser.setDLName(jwSpeciality.getName());
                        JwSpeciality zy = jwSpecialityMapper.selectById(jwCourse.getZyId());
                        jwSemesterCourseUser.setZYName(zy.getName());
                        JwSpeciality bx = jwSpecialityMapper.selectById(jwCourse.getBxId());
                        jwSemesterCourseUser.setBXName(bx.getName());
                        Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                        jwSemesterCourseUser.setFee(order.getPayCash());
                        Student student = studentMapper.selectById(jwSemesterCourseUser.getStudentId());
                        jwSemesterCourseUser.setStuName(student.getUsername());
                        jwSemesterCourseUser.setPhone(student.getMobile());

                    }
                }


            } else {
                page  = jwSemesterCourseUserMapper.selectPage(page,new QueryWrapper<JwSemesterCourseUser>()
                        .eq("course_id", eventDynamicsModel.getCourseId()).eq("semester_id", eventDynamicsModel.getId())
                        .eq("state", 1));
                if (!page.getRecords().isEmpty()) {
                    for (JwSemesterCourseUser jwSemesterCourseUser : page.getRecords()) {
                        Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                                .eq("course_id", eventDynamicsModel.getCourseId()).in("semester_id", collect)
                                .eq("state", 1).eq("student_id", jwSemesterCourseUser.getStudentId()));
                        if (aLong > 0) {
                            JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                            jwSemesterCourseUser.setCourseName(jwCourse.getName());
                            jwSemesterCourseUser.setSemesterName(jwSemester.getName());
                            JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(jwCourse.getDlId());
                            jwSemesterCourseUser.setDLName(jwSpeciality.getName());
                            JwSpeciality zy = jwSpecialityMapper.selectById(jwCourse.getZyId());
                            jwSemesterCourseUser.setZYName(zy.getName());
                            JwSpeciality bx = jwSpecialityMapper.selectById(jwCourse.getBxId());
                            jwSemesterCourseUser.setBXName(bx.getName());
                            Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                            jwSemesterCourseUser.setFee(order.getPayCash());
                            Student student = studentMapper.selectById(jwSemesterCourseUser.getStudentId());
                            jwSemesterCourseUser.setStuName(student.getUsername());
                            jwSemesterCourseUser.setPhone(student.getMobile());
                            //jwSemesterCourseUsers.add(jwSemesterCourseUser);
                        }
                    }
                }

            }
        }
        return page;
    }

    @Override
    public List<JwSpeciality> kqdl(EventDynamicsModel eventDynamicsModel) {
        List<JwSpeciality> specialities = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                .eq("parent_id", 0));
        List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                .eq("semester_id", eventDynamicsModel.getId())
                .eq("state", 1));
        if (jwSemesterCourseUsers.size()>0){
            HashMap<String, Object> map = new HashMap<>();
            for (JwSpeciality speciality : specialities) {
                map.put(speciality.getId()+"kq",0);
                map.put(speciality.getId()+"qq",0);
            }
            for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                List<JwSemesterCourseTimetable> timetableList = jwSemesterCourseTimetableMapper.selectList(
                        new QueryWrapper<JwSemesterCourseTimetable>()
                        .eq("semester_id", eventDynamicsModel.getId())
                        .eq("course_id", jwSemesterCourseUser.getCourseId())
                                .lt("rq",new Date()));
                if (timetableList.size()>0){
                    for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetableList) {
                        Long aLong = jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                                .eq("timetable_id", jwSemesterCourseTimetable.getId())
                                .eq("student_id", jwSemesterCourseUser.getStudentId()));
                        Long aLong1 = jwSemesterCourseUserQjMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQj>()
                                .eq("timetable_id", jwSemesterCourseTimetable.getId())
                                .eq("student_id", jwSemesterCourseUser.getStudentId()));
                        if (aLong+aLong1<2)
                            map.put(jwCourse.getDlId()+"qq",(Integer)map.get(jwCourse.getDlId()+"qq")+1);
                        else
                            map.put(jwCourse.getDlId()+"kq",(Integer)map.get(jwCourse.getDlId()+"qq")+1);
                    }

                }

            }
            for (JwSpeciality speciality : specialities) {
                Integer o = (Integer)map.get(speciality.getId() + "kq");
                Integer o1 = (Integer)map.get(speciality.getId() + "qq");
                speciality.setSums(o+o1);
                BigDecimal kq = new BigDecimal(o);
                BigDecimal qq = new BigDecimal(o1);
                BigDecimal sum = kq.add(qq);
                if (sum.compareTo(new BigDecimal(0))==0){
                    speciality.setKq(new BigDecimal(0));
                    speciality.setQq(new BigDecimal(0));
                }else {
                    speciality.setKq(kq.divide(sum, 2, BigDecimal.ROUND_HALF_UP));
                    speciality.setQq(new BigDecimal(1).subtract(speciality.getKq()));
                }

            }

        }else {
            for (JwSpeciality speciality : specialities) {
                speciality.setKq(new BigDecimal(0));
                speciality.setQq(new BigDecimal(0));
                speciality.setSums(0);
            }
        }
        return specialities;
    }

    @Override
    public List<JwSpeciality> kqzy(EventDynamicsModel eventDynamicsModel) {
        List<JwSpeciality> specialities = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                .eq("parent_id", eventDynamicsModel.getParentId()));
        List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                .eq("semester_id", eventDynamicsModel.getId())
                .eq("state", 1));
        if (jwSemesterCourseUsers.size()>0){
            HashMap<String, Object> map = new HashMap<>();
            for (JwSpeciality speciality : specialities) {
                map.put(speciality.getId()+"kq",0);
                map.put(speciality.getId()+"qq",0);
            }
            for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                List<JwSemesterCourseTimetable> timetableList = jwSemesterCourseTimetableMapper.selectList(
                        new QueryWrapper<JwSemesterCourseTimetable>()
                                .eq("semester_id", eventDynamicsModel.getId())
                                .eq("course_id", jwSemesterCourseUser.getCourseId())
                                .lt("rq",new Date()));
                if (timetableList.size()>0){
                    for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetableList) {
                        Long aLong = jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                                .eq("timetable_id", jwSemesterCourseTimetable.getId())
                                .eq("student_id", jwSemesterCourseUser.getStudentId()));
                        Long aLong1 = jwSemesterCourseUserQjMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQj>()
                                .eq("timetable_id", jwSemesterCourseTimetable.getId())
                                .eq("student_id", jwSemesterCourseUser.getStudentId()));
                        if (aLong+aLong1<2)
                            map.put(jwCourse.getZyId()+"qq",(Integer)map.get(jwCourse.getDlId()+"qq")+1);
                        else
                            map.put(jwCourse.getZyId()+"kq",(Integer)map.get(jwCourse.getDlId()+"qq")+1);
                    }

                }

            }
            if (eventDynamicsModel.getState()==0){
                Integer sum1 = 0;
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality + "kq");
                    sum1 = o +sum1;
                }
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality + "kq");
                    speciality.setKq(new BigDecimal(o).divide(new BigDecimal(sum1), 2, BigDecimal.ROUND_HALF_UP));
                    //speciality.setQq(new BigDecimal(1).subtract(speciality.getKq()));
                }
            }else {
                Integer sum1 = 0;
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality + "qq");
                    sum1 = o +sum1;
                }
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality + "qq");
                    speciality.setKq(new BigDecimal(o).divide(new BigDecimal(sum1), 2, BigDecimal.ROUND_HALF_UP));
                    //speciality.setQq(new BigDecimal(1).subtract(speciality.getKq()));
                }

            }
        }else {
            for (JwSpeciality speciality : specialities) {
                speciality.setKq(new BigDecimal(0));
                speciality.setQq(new BigDecimal(0));
                speciality.setSums(0);
            }
        }
        return specialities;
    }

    @Override
    public List<JwSpeciality> kqkc(EventDynamicsModel eventDynamicsModel) {
        List<JwSpeciality> specialities = jwSpecialityMapper.selectList(new QueryWrapper<JwSpeciality>()
                .eq("parent_id", eventDynamicsModel.getParentId()));
        List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                .eq("semester_id", eventDynamicsModel.getId())
                .eq("state", 1));
        if (jwSemesterCourseUsers.size()>0){
            HashMap<String, Object> map = new HashMap<>();
            for (JwSpeciality speciality : specialities) {
                map.put(speciality.getId()+"kq",0);
                map.put(speciality.getId()+"qq",0);
            }
            for (JwSemesterCourseUser jwSemesterCourseUser : jwSemesterCourseUsers) {
                JwCourse jwCourse = jwCourseMapper.selectById(jwSemesterCourseUser.getCourseId());
                List<JwSemesterCourseTimetable> timetableList = jwSemesterCourseTimetableMapper.selectList(
                        new QueryWrapper<JwSemesterCourseTimetable>()
                                .eq("semester_id", eventDynamicsModel.getId())
                                .eq("course_id", jwSemesterCourseUser.getCourseId())
                                .lt("rq",new Date()));
                if (timetableList.size()>0){
                    for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetableList) {
                        Long aLong = jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                                .eq("timetable_id", jwSemesterCourseTimetable.getId())
                                .eq("student_id", jwSemesterCourseUser.getStudentId()));
                        Long aLong1 = jwSemesterCourseUserQjMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQj>()
                                .eq("timetable_id", jwSemesterCourseTimetable.getId())
                                .eq("student_id", jwSemesterCourseUser.getStudentId()));
                        if (aLong+aLong1<2)
                            map.put(jwCourse.getBxId()+"qq",(Integer)map.get(jwCourse.getDlId()+"qq")+1);
                        else
                            map.put(jwCourse.getBxId()+"kq",(Integer)map.get(jwCourse.getDlId()+"qq")+1);
                    }

                }

            }
            if (eventDynamicsModel.getState()==0){
                Integer sum1 = 0;
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality.getId() + "kq");
                    sum1 = o +sum1;
                }
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality.getId() + "kq");
                    if (sum1==0)
                        speciality.setKq(new BigDecimal(0));
                    else
                        speciality.setKq(new BigDecimal(o).divide(new BigDecimal(sum1), 2, BigDecimal.ROUND_HALF_UP));
                    //speciality.setQq(new BigDecimal(1).subtract(speciality.getKq()));
                }
            }else {
                Integer sum1 = 0;
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality.getId() + "qq");
                    sum1 = o +sum1;
                }
                for (JwSpeciality speciality : specialities) {
                    Integer o = (Integer)map.get(speciality.getId() + "qq");
                    speciality.setKq(new BigDecimal(o).divide(new BigDecimal(sum1), 2, BigDecimal.ROUND_HALF_UP));
                    //speciality.setQq(new BigDecimal(1).subtract(speciality.getKq()));
                }

            }
        }else {
            for (JwSpeciality speciality : specialities) {
                speciality.setKq(new BigDecimal(0));
                speciality.setQq(new BigDecimal(0));
                speciality.setSums(0);
            }
        }
        return specialities;
    }

    @Override
    public Page<KQTeacherToStudent> kqjs(EventDynamicsModel eventDynamicsModel) {
        String strDateTime3 = DateTimeUtil.getStrDateTime3(new Date());
        eventDynamicsModel.setNowDate(strDateTime3);
        Page<KQTeacherToStudent> page = new Page<>(eventDynamicsModel.getPage(), eventDynamicsModel.getSize());
        page = jwSemesterCourseTeacherQdMapper.kqjs(page,eventDynamicsModel);
        return page;
    }

    @Override
    public Page<KQTeacherToStudent> kqxy(EventDynamicsModel eventDynamicsModel) {
        Page<KQTeacherToStudent> page = new Page<>(eventDynamicsModel.getPage(), eventDynamicsModel.getSize());
        page = jwSemesterCourseTeacherQdMapper.kqxy(page,eventDynamicsModel);
        return page;
    }

    @Override
    public Page<KQTeacherToStudent> qqjs(EventDynamicsModel eventDynamicsModel) {
        Page<KQTeacherToStudent> page = new Page<>(eventDynamicsModel.getPage(), eventDynamicsModel.getSize());
        page = jwSemesterCourseTeacherQdMapper.qqjs(page,eventDynamicsModel);
        return page;
    }

    @Override
    public Page<KQTeacherToStudent> qqxy(EventDynamicsModel eventDynamicsModel) {
        Page<KQTeacherToStudent> page = new Page<>(eventDynamicsModel.getPage(), eventDynamicsModel.getSize());
        page = jwSemesterCourseTeacherQdMapper.qqxy(page,eventDynamicsModel);
        return page;
    }

    @Override
    public Kqtj kqOrqq(EventDynamicsModel eventDynamicsModel) {
        Kqtj kqtj = new Kqtj();
        long day=86400000;
        if (eventDynamicsModel.getState()==0) {
            String strDate1 = DateTimeUtil.getStrDateTime3(new Date());
            Date date = new Date();
            //把当前时间转化为时间戳
            long time = date.getTime();
            //定义一天的时间戳86400000
            String strDate2 = DateTimeUtil.getStrDateTime3(new Date(time + day));
            Long time1 = jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                    .like("create_time", strDate1));
            kqtj.setKqxssums(time1);
            Long time2= jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                    .like("create_time", strDate2));
            if (time1==0)
                kqtj.setKqxshb(new BigDecimal(0));
            else if (time1>0&&time2==0)
                kqtj.setKqxshb(new BigDecimal(100));
            else if (time1>0&&time2>0)
                kqtj.setKqxshb(new BigDecimal(time1).divide(new BigDecimal(time2),BigDecimal.ROUND_CEILING));
            Long aLong = jwSemesterCourseTeacherQdMapper.selectCount(new QueryWrapper<JwSemesterCourseTeacherQd>()
                    .eq("create_time", strDate1));
            kqtj.setKqjssums(aLong);
            Long aLong1 = jwSemesterCourseTeacherQdMapper.selectCount(new QueryWrapper<JwSemesterCourseTeacherQd>()
                    .eq("create_time", strDate2));
            if (aLong==0)
                kqtj.setKqjshb(new BigDecimal(0));
            else if (aLong>0&&aLong1==0)
                kqtj.setKqjshb(new BigDecimal(100));
            else if (aLong>0&&aLong1>0)
                kqtj.setKqjshb(new BigDecimal(aLong).divide(new BigDecimal(aLong1),BigDecimal.ROUND_CEILING));
            //过期学员
            List<JwSemesterCourseTimetable> timetables = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                    .like("rq", strDate1).isNotNull("course_id"));
            List<JwSemesterCourseTimetable> timetables1 = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                    .like("rq", strDate2).isNotNull("course_id"));
            if (timetables.size()>0&&timetables1.size()>0){
                Long sum1 = 0L;
                Long sum2 = 0L;
                Long sum3 = 0L;
                Long sum4 = 0L;
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(timetable.getId(), null);
                    sum1=gqxy.size()+sum1;
                }
                kqtj.setQqxssums(sum1);
                for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetables1) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(jwSemesterCourseTimetable.getId(), null);
                    sum2=gqxy.size()+sum2;
                }
                kqtj.setQqxshb(new BigDecimal(sum1).divide(new BigDecimal(sum1),BigDecimal.ROUND_CEILING));
                //过期教师
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(timetable.getId(), null);
                    sum3=gqxy.size()+sum3;
                }
                kqtj.setQqjssums(sum3);
                for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetables1) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(jwSemesterCourseTimetable.getId(), null);
                    sum4=gqxy.size()+sum4;
                }
                kqtj.setKqjshb(new BigDecimal(sum3).divide(new BigDecimal(sum4),BigDecimal.ROUND_CEILING));
            }else if (timetables.size()==0&&timetables1.size()>0){
                kqtj.setQqxssums(0L);
                kqtj.setQqjssums(0L);
                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setQqjshb(new BigDecimal(0));
            }
            else if (timetables.size()>0&&timetables1.size()==0){
                Long sum1 = 0L;
                Long sum3 = 0L;
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(timetable.getId(), null);
                    sum1=gqxy.size()+sum1;
                }
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(timetable.getId(), null);
                    sum3=gqxy.size()+sum3;
                }
                kqtj.setQqxssums(sum1);
                kqtj.setQqjssums(sum3);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setQqjshb(new BigDecimal(100));
            }

        }else if (eventDynamicsModel.getState()==1){
            //本周一
            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());
            //上上周左
            String strDate3 = DateTimeUtil.getStrDateTime3(new Date(first.getTime() - day*8));
            Long time1 = jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                            .gt("create_time",first).lt("create_time",new Date()));
            kqtj.setKqxssums(time1);
            Long time2= jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                    .gt("create_time",strDate3).lt("create_time",first));
            if (time1==0)
                kqtj.setKqxshb(new BigDecimal(0));
            else if (time1>0&&time2==0)
                kqtj.setKqxshb(new BigDecimal(100));
            else if (time1>0&&time2>0)
                kqtj.setKqxshb(new BigDecimal(time1).divide(new BigDecimal(time2),BigDecimal.ROUND_CEILING));
            Long aLong = jwSemesterCourseTeacherQdMapper.selectCount(new QueryWrapper<JwSemesterCourseTeacherQd>()
                            .gt("create_time",first).lt("create_time",new Date())
                    );
            kqtj.setKqjssums(aLong);
            Long aLong1 = jwSemesterCourseTeacherQdMapper.selectCount(new QueryWrapper<JwSemesterCourseTeacherQd>()
                    .gt("create_time",strDate3).lt("create_time",first).isNotNull("course_id"));
            if (aLong==0)
                kqtj.setKqjshb(new BigDecimal(0));
            else if (aLong>0&&aLong1==0)
                kqtj.setKqjshb(new BigDecimal(100));
            else if (aLong>0&&aLong1>0)
                kqtj.setKqjshb(new BigDecimal(aLong).divide(new BigDecimal(aLong1),BigDecimal.ROUND_CEILING));
            //过期学员
            List<JwSemesterCourseTimetable> timetables = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                    .gt("rq",first).lt("rq",new Date()));
            List<JwSemesterCourseTimetable> timetables1 = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                    .gt("rq",strDate3).lt("rq",first).isNotNull("course_id"));
            if (timetables.size()>0&&timetables1.size()>0){
                Long sum1 = 0L;
                Long sum2 = 0L;
                Long sum3 = 0L;
                Long sum4 = 0L;
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(timetable.getId(), null);
                    sum1=gqxy.size()+sum1;
                }
                kqtj.setQqxssums(sum1);
                for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetables1) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(jwSemesterCourseTimetable.getId(), null);
                    sum2=gqxy.size()+sum2;
                }
                kqtj.setQqxshb(new BigDecimal(sum1).divide(new BigDecimal(sum1),BigDecimal.ROUND_CEILING));
                //过期教师
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(timetable.getId(), null);
                    sum3=gqxy.size()+sum3;
                }
                kqtj.setQqjssums(sum3);
                for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetables1) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(jwSemesterCourseTimetable.getId(), null);
                    sum4=gqxy.size()+sum4;
                }
                kqtj.setKqjshb(new BigDecimal(sum3).divide(new BigDecimal(sum4),BigDecimal.ROUND_CEILING));
            }else if (timetables.size()==0&&timetables1.size()>0){
                kqtj.setQqxssums(0L);
                kqtj.setQqjssums(0L);
                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setQqjshb(new BigDecimal(0));
            }
            else if (timetables.size()>0&&timetables1.size()==0){
                Long sum1 = 0L;
                Long sum3 = 0L;
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(timetable.getId(), null);
                    sum1=gqxy.size()+sum1;
                }
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(timetable.getId(), null);
                    sum3=gqxy.size()+sum3;
                }
                kqtj.setQqxssums(sum1);
                kqtj.setQqjssums(sum3);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setQqjshb(new BigDecimal(100));
            }

        }else {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            Calendar cal_1=Calendar.getInstance();//获取当前日期
            cal_1.add(Calendar.MONTH, -1);
            cal_1.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天
            String first = format.format(cal_1.getTime());

            Calendar c = Calendar.getInstance();
            c.add(Calendar.MONTH, 0);
            c.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天
            String strDate3 = format.format(c.getTime());


//            //本周一
//            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());
//            //上上周左
//            String strDate3 = DateTimeUtil.getStrDateTime3(new Date(first.getTime() - day*8));
            Long time1 = jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                    .gt("create_time",first).lt("create_time",new Date()));
            kqtj.setKqxssums(time1);
            Long time2= jwSemesterCourseUserQdMapper.selectCount(new QueryWrapper<JwSemesterCourseUserQd>()
                    .gt("create_time",strDate3).lt("create_time",first));
            if (time1==0)
                kqtj.setKqxshb(new BigDecimal(0));
            else if (time1>0&&time2==0)
                kqtj.setKqxshb(new BigDecimal(100));
            else if (time1>0&&time2>0)
                kqtj.setKqxshb(new BigDecimal(time1).divide(new BigDecimal(time2),BigDecimal.ROUND_CEILING));
            Long aLong = jwSemesterCourseTeacherQdMapper.selectCount(new QueryWrapper<JwSemesterCourseTeacherQd>()
                    .gt("create_time",first).lt("create_time",new Date())
            );
            kqtj.setKqjssums(aLong);
            Long aLong1 = jwSemesterCourseTeacherQdMapper.selectCount(new QueryWrapper<JwSemesterCourseTeacherQd>()
                    .gt("create_time",strDate3).lt("create_time",first).isNotNull("course_id"));
            if (aLong==0)
                kqtj.setKqjshb(new BigDecimal(0));
            else if (aLong>0&&aLong1==0)
                kqtj.setKqjshb(new BigDecimal(100));
            else if (aLong>0&&aLong1>0)
                kqtj.setKqjshb(new BigDecimal(aLong).divide(new BigDecimal(aLong1),BigDecimal.ROUND_CEILING));
            //过期学员
            List<JwSemesterCourseTimetable> timetables = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                    .gt("rq",first).lt("rq",new Date()));
            List<JwSemesterCourseTimetable> timetables1 = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                    .gt("rq",strDate3).lt("rq",first).isNotNull("course_id"));
            if (timetables.size()>0&&timetables1.size()>0){
                Long sum1 = 0L;
                Long sum2 = 0L;
                Long sum3 = 0L;
                Long sum4 = 0L;
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(timetable.getId(), null);
                    sum1=gqxy.size()+sum1;
                }
                kqtj.setQqxssums(sum1);
                for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetables1) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(jwSemesterCourseTimetable.getId(), null);
                    sum2=gqxy.size()+sum2;
                }
                kqtj.setQqxshb(new BigDecimal(sum1).divide(new BigDecimal(sum1),BigDecimal.ROUND_CEILING));
                //过期教师
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(timetable.getId(), null);
                    sum3=gqxy.size()+sum3;
                }
                kqtj.setQqjssums(sum3);
                for (JwSemesterCourseTimetable jwSemesterCourseTimetable : timetables1) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(jwSemesterCourseTimetable.getId(), null);
                    sum4=gqxy.size()+sum4;
                }
                kqtj.setKqjshb(new BigDecimal(sum3).divide(new BigDecimal(sum4),BigDecimal.ROUND_CEILING));
            }else if (timetables.size()==0&&timetables1.size()>0){
                kqtj.setQqxssums(0L);
                kqtj.setQqjssums(0L);
                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setQqjshb(new BigDecimal(0));
            }
            else if (timetables.size()>0&&timetables1.size()==0){
                Long sum1 = 0L;
                Long sum3 = 0L;
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(timetable.getId(), null);
                    sum1=gqxy.size()+sum1;
                }
                for (JwSemesterCourseTimetable timetable : timetables) {
                    List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqjs(timetable.getId(), null);
                    sum3=gqxy.size()+sum3;
                }
                kqtj.setQqxssums(sum1);
                kqtj.setQqjssums(sum3);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setQqjshb(new BigDecimal(100));
            }




        }
        return kqtj;
    }

    public List<JwSemesterCourseUserDto> kcb(JwSemesterCourseUserVo vo) {
        List<JwSemesterCourseUserDto> kcb = jwSemesterCourseUserMapper.kcb(vo);
        return kcb;
    }

    @Override
    public IPage<KcbmxxDto> kcbmxx(JwSemesterCourseUserVo vo) {
        IPage<KcbmxxDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        IPage<KcbmxxDto> kcbmxx = jwSemesterCourseUserMapper.kcbmxx(iPage,vo);
        for (int i = 0;i< iPage.getRecords().size();i++){
            Organization organization = organizationMapper.selectById(iPage.getRecords().get(i).getOrganizationId());
            iPage.getRecords().get(i).setOrganizationName(organization.getName());
        }
        return kcbmxx;
    }

    @Override
    public void qrxxsf(Order o) {
        JwSemesterCourseUser jwSemesterCourseUser1 = jwSemesterCourseUserMapper.selectById(o.getId());
        jwSemesterCourseUser1.setState(1);
        jwSemesterCourseUserMapper.updateById(jwSemesterCourseUser1);

        Order order = orderMapper.selectById(jwSemesterCourseUser1.getOrderId());
        order.setPayType(3);
        order.setOrderState(1);
        order.setPayState(1);
        order.setXxzfqrrUserId(UserThreadLocal.get().getId());
        order.setZfsjTime(new Date());
        order.setXxzfbz(o.getXxzfbz());
        order.setPayCash(o.getPayCash());
        orderMapper.updateById(order);
    }

    @Override
    public KcbmxxDto bmxq(Long id) {
        KcbmxxDto bmxq = jwSemesterCourseUserMapper.bmxq(id);
        QueryWrapper<JwSemesterCourseKctkXq> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("zqbmxx_id",id);
        queryWrapper.orderByDesc("id");
        List<JwSemesterCourseKctkXq> jwSemesterCourseKctkXqs = jwSemesterCourseKctkXqMapper.selectList(queryWrapper);
        if (jwSemesterCourseKctkXqs!=null && jwSemesterCourseKctkXqs.size()>0){
            JwSemesterCourseKctkXq jwSemesterCourseKctkXq =jwSemesterCourseKctkXqs.get(0);
            Integer kczt=1;//待处理
            Integer czfs = jwSemesterCourseKctkXq.getCzfs();
            if (czfs==null){
                kczt=1;//待处理
            }else if (czfs==1){
                kczt=2;//已退款
            }else if (czfs==2){
                Integer fylx = jwSemesterCourseKctkXq.getFylx();
                if(fylx==0 || fylx==1 || fylx==3 || fylx==4){
                    kczt=3;//已调课
                }else{
                    kczt=4;//等待线上补交费用
                }
            }
            bmxq.setKczt(kczt);
        }
        Order order = orderMapper.selectById(bmxq.getOrderId());
        if (order!=null){
            User user = userMapper.selectById(order.getXxzfqrrUserId());
            if (user!=null){
                bmxq.setXxzfqrrUserName(user.getNickname());
                bmxq.setXxzfbz(order.getXxzfbz());
            }

        }
        return bmxq;
    }

    @Override
    public Map<String, Object> bmkc(OrderVo orderVo) {


        Order order=new Order();
        Map<String,Object> map=new HashMap<>();
        Long userId = orderVo.getUserId();


        BigDecimal originalPrice=new BigDecimal(0);//原价
        BigDecimal currentPrice=new BigDecimal(0);//实际金额
        BigDecimal postageMoney=new BigDecimal(0);//邮费
        Long organizationId=null;
        String orderNumber= CommonUtil.generateOrderId();//订单号

        UserAddress address = userAddressMapper.selectById(orderVo.getUserAddressId());

        if (orderVo.getType()==5){
            QueryWrapper<User> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("phone",orderVo.getPhone());
            queryWrapper.eq("type",30);
            User user1 = userMapper.selectOne(queryWrapper);
            if (user1==null){
                throw new MyException("手机号不存在");
            }
            order.setUserId(user1.getId());
        }else {
            order.setUserId(userId);
        }

        order.setPayState(0);
        order.setPayType(orderVo.getPayType());
        order.setOrderState(0);
        order.setIsRefund(0);
        order.setRefundPrice(new BigDecimal(0));
        order.setType(orderVo.getType());
        order.setOrderCode(orderNumber);
        order.setSfwc(0);
        order.setRemarks(orderVo.getRemarks());
        order.setYhkj(0);
        Date dateAfter = DateTimeUtil.getDateAfter(new Date(), 1);
        order.setSxsjTime(dateAfter);

        if (address!=null){
            order.setConsigneeName(address.getName());
            order.setConsigneePhone(address.getPhone());
            order.setConsigneeAddress(address.getAddress());
            order.setConsigneeHouseNumber(address.getHouseNumber());
        }
        List<OrderDetailsVo> list = orderVo.getList();
        for (int i = 0; i < list.size(); i++) {
            Long orderId = OrderNoUtil.generateOrderNoNumber();
            order.setId(orderId);
            OrderDetailsVo orderDetailsVo = list.get(i);
            OrderDetails orderDetails=new OrderDetails();
            orderDetails.setOrderId(orderId);
            orderDetails.setStudentId(orderDetailsVo.getStudentId());
            orderDetails.setGlId(orderDetailsVo.getId());
            orderDetails.setSpecificationsId(orderDetailsVo.getSpecificationsId());
            orderDetails.setNumber(orderDetailsVo.getNumber());

            if ( orderVo.getType()==3 || orderVo.getType()==4 || orderVo.getType()==5){
                CommodityInformation information = commodityInformationMapper.selectById(orderDetailsVo.getId());
                organizationId=information.getOrganizationId();

                if(orderVo.getType()==3 || orderVo.getType()==4 ){
                    CommoditySpecifications commoditySpecifications = commoditySpecificationsMapper.selectById(orderDetailsVo.getSpecificationsId());
                    if (orderVo.getType()==4){
                        if (commoditySpecifications.getNumber().compareTo(orderDetailsVo.getNumber())==-1){
                            throw new MyException("库存不足");
                        }
                        commoditySpecifications.setNumber(commoditySpecifications.getNumber()-orderDetailsVo.getNumber());
                        commoditySpecifications.setNumberFreeze(commoditySpecifications.getNumberFreeze()-orderDetailsVo.getNumber());
                        commoditySpecificationsMapper.updateById(commoditySpecifications);
                    }
                    orderDetails.setOriginalPrice(commoditySpecifications.getOriginalPrice());
                    orderDetails.setCurrentPrice(commoditySpecifications.getCurrentPrice());
                }else {
                    orderDetails.setOriginalPrice(information.getOriginalPrice());
                    orderDetails.setCurrentPrice(information.getCurrentPrice());
                    orderDetails.setYxts(information.getYxts());
                }

                orderDetails.setPostageMoney(information.getYf());
                orderDetails.setYjfs(information.getYjfs());
                orderDetails.setLqdz(information.getLqdz());
                orderDetails.setThansz(information.getThansz());


            }else if (orderVo.getType()==2){

//                JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(orderDetailsVo.getId());
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(orderDetailsVo.getId());
                JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());


                QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
                queryWrapper.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
                queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
                queryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
                queryWrapper.eq("student_id",orderDetailsVo.getStudentId());
                boolean exists = jwSemesterCourseUserMapper.exists(queryWrapper);
                if (exists){
                    throw new MyException("请不要重复报名");
                }


                orderDetails.setOriginalPrice(course.getFy());
                orderDetails.setCurrentPrice(course.getFy());
                orderDetailsVo.setNumber(1);
                orderDetails.setNumber(1);
                orderDetails.setPostageMoney(new BigDecimal(0));
                organizationId=jwSemesterClassroomCourse.getOrganizationId();
            } else {
                throw new MyException("商品信息错误");
            }

//                JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(orderDetailsVo.getId());
//                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(orderDetailsVo.getId());
//                JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());
//
//
//                QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
//                queryWrapper.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
//                queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
//                queryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
//                queryWrapper.eq("student_id",orderDetailsVo.getStudentId());
//                queryWrapper.eq("state",1);
//                boolean exists = jwSemesterCourseUserMapper.exists(queryWrapper);
//                if (exists){
//                    throw new MyException("请不要重复报名");
//                }
//
//
//                orderDetails.setOriginalPrice(course.getFy());
//                orderDetails.setCurrentPrice(course.getFy());
//                orderDetailsVo.setNumber(1);
//                orderDetails.setNumber(1);
//                orderDetails.setPostageMoney(new BigDecimal(0));
//                organizationId=jwSemesterClassroomCourse.getOrganizationId();

            orderDetails.setRefundPrice(new BigDecimal(0));

            originalPrice=originalPrice.add(orderDetails.getOriginalPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            currentPrice=currentPrice.add(orderDetails.getCurrentPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            postageMoney=postageMoney.add(orderDetails.getPostageMoney());
            orderDetailsMapper.insert(orderDetails);

            order.setOriginalPrice(orderDetails.getOriginalPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            order.setCurrentPrice(orderDetails.getCurrentPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            order.setPostageMoney(orderDetails.getPostageMoney());
            order.setOrganizationId(organizationId);
            order.setSqshz(0);
            order.setPayCash(currentPrice.add(orderDetails.getPostageMoney()));
            if (order.getPayType()==3 || order.getPayType()==9){
                order.setPayState(1);
            }
            orderMapper.insert(order);
            if (orderVo.getType()==2){
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(orderDetailsVo.getId());

                JwSemesterCourseUser jwSemesterCourseUser=new JwSemesterCourseUser();
                jwSemesterCourseUser.setSemesterId(jwSemesterClassroomCourse.getSemesterId());
                jwSemesterCourseUser.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
                jwSemesterCourseUser.setCourseId(jwSemesterClassroomCourse.getCourseId());
                jwSemesterCourseUser.setUserId(order.getUserId());
                jwSemesterCourseUser.setStudentId(orderDetails.getStudentId());
                jwSemesterCourseUser.setState(0);
                jwSemesterCourseUser.setOrderId(order.getId());
                jwSemesterCourseUserMpper.insert(jwSemesterCourseUser);
            }
        }

        if (currentPrice.compareTo(new BigDecimal(0))<1){
            //免费
            wxService.zfcgcz(orderNumber,9);
            map.put("orderId",order.getId());
            map.put("time", DateTimeUtil.getStrDateTime(new Date()));
            map.put("zfzt",1);
            return map;
        }

        String fee=currentPrice.multiply(new BigDecimal(100)).intValue()+"";
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(organizationId);
            MyWXPayConfig wxPayConfig = new MyWXPayConfig();
            wxPayConfig.setAppID(organizationPayConfig.getAppId());
            wxPayConfig.setKey(organizationPayConfig.getKeyId());
            wxPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(wxPayConfig);
            Map<String, String> data = new HashMap<>();
            data.put("body", "购买商品");
            data.put("out_trade_no", orderNumber);
            String nonceStr = WXPayUtil.generateNonceStr();
            data.put("nonce_str", nonceStr);
            data.put("fee_type", "CNY");
            String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
//            data.put("time_expire",format);
//            data.put("openid", user.getOpenId());
            data.put("total_fee", fee);
            data.put("spbill_create_ip", "127.0.0.1");
            data.put("trade_type", "NATIVE");//JSAPI
            data.put("notify_url", url + "/wx/callback");
            Map<String, String> result = wxPay.unifiedOrder(data);
            if (result != null) {
                String returnMsg = result.get("return_msg");
                String returnCode = result.get("return_code");
                if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {

                    String code_url = result.get("code_url");
                    Map<String, String> resultMap = new HashMap<>();
                    resultMap.put("appId", result.get("appid"));
                    resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
                    resultMap.put("nonceStr", nonceStr);
                    resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
                    SignType signType = SignType.MD5;
                    resultMap.put("signType", signType.name());
                    String signature = null;
                    signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);

                    resultMap.put("paySign", signature);
                    resultMap.put("orderId", orderNumber);
                    resultMap.put("codeUrl", code_url);
                    map.put("payMessage",resultMap);


                    map.put("orderId",order.getId());
                    map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                    map.put("zfzt",0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new MyException("生成微信支付订单失败");
        }

        return map;
    }

    @Override
    public Kqtj cwtj(PageVo vo) {
        Kqtj kqtj = new Kqtj();
        long day=86400000;
        BigDecimal bigDecimal1 = new BigDecimal(0);
        BigDecimal bigDecimal2 = new BigDecimal(0);
        BigDecimal bigDecimal3 = new BigDecimal(0);
        BigDecimal bigDecimal4 = new BigDecimal(0);
        if (vo.getState()==1) {
            //本周一
            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());
            //上上周左
            String strDate1 = DateTimeUtil.getStrDateTime3(new Date(first.getTime() - day * 8));

            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", first));

            Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", first));


            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", first)
                    .gt("create_time", strDate1));

            Long aLong1 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", first)
                    .gt("create_time", strDate1));

            if (aLong > 0 && aLong1 > 0) {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list2) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal2 = bigDecimal2.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                BigDecimal subtract = bigDecimal1.subtract(bigDecimal2);
                kqtj.setQqxshb(subtract.divide(bigDecimal2, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong).subtract(new BigDecimal(aLong1));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong1), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong == 0 && aLong1 > 0) {

                kqtj.setKqxshb(new BigDecimal(0));

                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setKqxssums(0L);

                kqtj.setKqxshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setKqxssums(aLong);
                kqtj.setKqxshb1(new BigDecimal(100));

            }


            List<JwSemesterCourseUser> list3 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", first));

            Long aLong2 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", first));

            List<JwSemesterCourseUser> list4 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", first)
                    .gt("create_time", strDate1));

            Long aLong3 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", first)
                    .gt("create_time", strDate1));

            if (aLong2 > 0 && aLong3 > 0) {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list4) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal4 = bigDecimal4.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                BigDecimal subtract = bigDecimal3.subtract(bigDecimal4);
                kqtj.setQqjshb(subtract.divide(bigDecimal4, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong2).subtract(new BigDecimal(aLong3));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong3), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong2 == 0 && aLong3 > 0) {

                kqtj.setKqjshb(new BigDecimal(0));

                kqtj.setQqjshb(new BigDecimal(0));
                kqtj.setKqjssums(0L);

                kqtj.setKqjshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                kqtj.setQqjshb(new BigDecimal(100));
                kqtj.setKqjssums(aLong2);
                kqtj.setKqjshb1(new BigDecimal(100));
            }
        }else if (vo.getState()==2) {

            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Calendar cal_1 = Calendar.getInstance();//获取当前日期
            cal_1.add(Calendar.MONTH, -1);
            cal_1.set(Calendar.DAY_OF_MONTH, 1);//设置为1号,当前日期既为本月第一天
            String format2 = format.format(cal_1.getTime());

            Calendar c = Calendar.getInstance();
            c.add(Calendar.MONTH, 0);
            c.set(Calendar.DAY_OF_MONTH, 1);//设置为1号,当前日期既为本月第一天
            String strDate3 = format.format(c.getTime());

            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", strDate3));

            Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", strDate3));


            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", strDate3)
                    .gt("create_time", format2));

            Long aLong1 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", strDate3)
                    .gt("create_time", format2));

            if (aLong > 0 && aLong1 > 0) {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list2) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal2 = bigDecimal2.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                BigDecimal subtract = bigDecimal1.subtract(bigDecimal2);
                kqtj.setQqxshb(subtract.divide(bigDecimal2, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong).subtract(new BigDecimal(aLong1));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong1), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong == 0 && aLong1 > 0) {

                kqtj.setKqxshb(new BigDecimal(0));

                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setKqxssums(0L);

                kqtj.setKqxshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setKqxssums(aLong);
                kqtj.setKqxshb1(new BigDecimal(100));

            }


            List<JwSemesterCourseUser> list3 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", strDate3));

            Long aLong2 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", new Date())
                    .gt("create_time", strDate3));

            List<JwSemesterCourseUser> list4 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", strDate3)
                    .gt("create_time", format2));

            Long aLong3 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", strDate3)
                    .gt("create_time", format2));

            if (aLong2 > 0 && aLong3 > 0) {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list4) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal4 = bigDecimal4.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                BigDecimal subtract = bigDecimal3.subtract(bigDecimal4);
                kqtj.setQqjshb(subtract.divide(bigDecimal4, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong2).subtract(new BigDecimal(aLong3));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong3), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong2 == 0 && aLong3 > 0) {

                kqtj.setKqjshb(new BigDecimal(0));

                kqtj.setQqjshb(new BigDecimal(0));
                kqtj.setKqjssums(0L);

                kqtj.setKqjshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                kqtj.setQqjshb(new BigDecimal(100));
                kqtj.setKqjssums(aLong2);
                kqtj.setKqjshb1(new BigDecimal(100));
            }
        }else if (vo.getState()==3){
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .eq("semester_id", vo.getId()));

            Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", new Date())
                    .eq("semester_id", vo.getId()));
            JwSemester jwSemester = jwSemesterMapper.selectById(vo.getId());
            List<JwSemester> skjsrq = jwSemesterMapper.selectList(new QueryWrapper<JwSemester>()
                    .lt("skjsrq", jwSemester.getSkksrq())
                    .orderByDesc("skjsrq"));

            if (aLong > 0 && !skjsrq.isEmpty()) {
                List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("state", 1)
                        .eq("semester_id", skjsrq.get(0).getId()));

                Long aLong1 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("state", 1)
                        .eq("semester_id", skjsrq.get(0).getId()));

                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list2) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal2 = bigDecimal2.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                BigDecimal subtract = bigDecimal1.subtract(bigDecimal2);
                kqtj.setQqxshb(subtract.divide(bigDecimal2, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong).subtract(new BigDecimal(aLong1));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong1), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong == 0 && !skjsrq.isEmpty()) {

                kqtj.setKqxshb(new BigDecimal(0));

                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setKqxssums(0L);

                kqtj.setKqxshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setKqxssums(aLong);
                kqtj.setKqxshb1(new BigDecimal(100));

            }


            List<JwSemesterCourseUser> list3 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .eq("semester_id", vo.getId()));

            Long aLong2 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .eq("semester_id", vo.getId()));



            if (aLong2 > 0 && !skjsrq.isEmpty()) {
                List<JwSemesterCourseUser> list4 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("tkzt", 1)
                        .eq("semester_id", skjsrq.get(0).getId()));

                Long aLong3 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                        .eq("tkzt", 1)
                        .eq("semester_id", skjsrq.get(0).getId()));

                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list4) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal4 = bigDecimal4.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                BigDecimal subtract = bigDecimal3.subtract(bigDecimal4);
                kqtj.setQqjshb(subtract.divide(bigDecimal4, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong2).subtract(new BigDecimal(aLong3));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong3), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong2 == 0 && !skjsrq.isEmpty()) {

                kqtj.setKqjshb(new BigDecimal(0));

                kqtj.setQqjshb(new BigDecimal(0));
                kqtj.setKqjssums(0L);

                kqtj.setKqjshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                kqtj.setQqjshb(new BigDecimal(100));
                kqtj.setKqjssums(aLong2);
                kqtj.setKqjshb1(new BigDecimal(100));
            }

        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(vo.getBeginTime());
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String format1 = format.format(c.getTime());

            c.setTime(vo.getOverTime());
            c.add(Calendar.YEAR, -1);
            String format2 = format.format(c.getTime());

            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", vo.getOverTime())
                    .gt("create_time", vo.getBeginTime()));

            Long aLong = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", vo.getOverTime())
                    .gt("create_time", vo.getBeginTime()));


            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", format2)
                    .gt("create_time", format1));

            Long aLong1 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("state", 1)
                    .lt("create_time", format2)
                    .gt("create_time", format1));

            if (aLong > 0 && aLong1 > 0) {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list2) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal2 = bigDecimal2.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                BigDecimal subtract = bigDecimal1.subtract(bigDecimal2);
                kqtj.setQqxshb(subtract.divide(bigDecimal2, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong).subtract(new BigDecimal(aLong1));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong1), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong == 0 && aLong1 > 0) {

                kqtj.setKqxshb(new BigDecimal(0));

                kqtj.setQqxshb(new BigDecimal(0));
                kqtj.setKqxssums(0L);

                kqtj.setKqxshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal1 = bigDecimal1.add(order.getPayCash());
                }
                kqtj.setKqxshb(bigDecimal1);
                kqtj.setQqxshb(new BigDecimal(100));
                kqtj.setKqxssums(aLong);
                kqtj.setKqxshb1(new BigDecimal(100));

            }


            List<JwSemesterCourseUser> list3 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", vo.getOverTime())
                    .gt("create_time", vo.getBeginTime()));

            Long aLong2 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", vo.getOverTime())
                    .gt("create_time", vo.getBeginTime()));

            List<JwSemesterCourseUser> list4 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", format2)
                    .gt("create_time", format1));

            Long aLong3 = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("tkzt", 1)
                    .lt("create_time", format2)
                    .gt("create_time", format1));

            if (aLong2 > 0 && aLong3 > 0) {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                for (JwSemesterCourseUser jwSemesterCourseUser : list4) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal4 = bigDecimal4.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                BigDecimal subtract = bigDecimal3.subtract(bigDecimal4);
                kqtj.setQqjshb(subtract.divide(bigDecimal4, BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
                kqtj.setKqxssums(aLong);
                BigDecimal subtract1 = new BigDecimal(aLong2).subtract(new BigDecimal(aLong3));
                kqtj.setKqxshb1(subtract1.divide(new BigDecimal(aLong3), BigDecimal.ROUND_CEILING).multiply(new BigDecimal(100)));
            } else if (aLong2 == 0 && aLong3 > 0) {

                kqtj.setKqjshb(new BigDecimal(0));

                kqtj.setQqjshb(new BigDecimal(0));
                kqtj.setKqjssums(0L);

                kqtj.setKqjshb1(new BigDecimal(0));

            } else {
                for (JwSemesterCourseUser jwSemesterCourseUser : list3) {
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    bigDecimal3 = bigDecimal3.add(order.getPayCash());
                }
                kqtj.setKqjshb(bigDecimal3);
                kqtj.setQqjshb(new BigDecimal(100));
                kqtj.setKqjssums(aLong2);
                kqtj.setKqjshb1(new BigDecimal(100));
            }

        }

        return kqtj;
    }

    @Override
    public Kqtj cptj(PageVo vo) {
        Kqtj kqtj = new Kqtj();
        if (vo.getState()==1){
            Calendar c = Calendar.getInstance();
            c.setTime(new Date());
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            String format1 = format.format(new Date());
            String format2 = format.format(c.getTime());

//            c.setTime(new Date());
//            c.add(Calendar.YEAR, -1);
//            String format2 = format.format(c.getTime());
            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", format1)
                    .eq("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", format2)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }
        } else if (vo.getState()==2){
            long day=86400000;
            Date date = new Date();
            long time = date.getTime();

            Calendar c = Calendar.getInstance();
            c.setTime(new Date(time-day));
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            String format1 = format.format(new Date());
            String format2 = format.format(c.getTime());

//            c.setTime(new Date());
//            c.add(Calendar.YEAR, -1);
//            String format2 = format.format(c.getTime());
            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", format1)
                    .eq("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", format2)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }

        }else if (vo.getState()==3){
            long day=86400000;
            Date date = new Date();
            long time = date.getTime();
            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());

            Calendar c = Calendar.getInstance();
            c.setTime(new Date());
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String format1 = format.format(new Date());
            String format2 = format.format(c.getTime());
            String format3 = format.format(first);

            c.setTime(first);
            c.add(Calendar.YEAR, -1);
            String format4 = format.format(c.getTime());


            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .gt("create_time", format2)
                            .lt("create_time",format1)
                    .ge("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .gt("create_time", format3)
                    .lt("create_time",format4)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }

        }else if (vo.getState()==4){
            long day=86400000;
            Date date = new Date();
            long time = date.getTime();
            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());
            Date date1 = new Date(first.getTime() - day);
            Date date2 = new Date(first.getTime() - day*7);


            Calendar c = Calendar.getInstance();
            c.setTime(date1);
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String format1 = format.format(date1);
            String format2 = format.format(c.getTime());
            String format3 = format.format(date2);

            c.setTime(date2);
            c.add(Calendar.YEAR, -1);
            String format4 = format.format(c.getTime());


            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .gt("create_time", format2)
                    .lt("create_time",format1)
                    .ge("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .gt("create_time", format3)
                    .lt("create_time",format4)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }

        }else if (vo.getState()==5){
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            Calendar cal_1=Calendar.getInstance();//获取当前日期
            cal_1.add(Calendar.MONTH, 0);
            cal_1.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天
            String first = format.format(cal_1.getTime());

//            Calendar c = Calendar.getInstance();
//            c.add(Calendar.MONTH, 0);
//            c.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天
//            String strDate3 = format.format(c.getTime());


//            long day=86400000;
//            Date date = new Date();
//            long time = date.getTime();
//            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());
//            Date date1 = new Date(first.getTime() - day);
//            Date date2 = new Date(first.getTime() - day*7);


            Calendar c = Calendar.getInstance();
            c.setTime(cal_1.getTime());
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");

            String format2 = format.format(c.getTime());


            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", first)
                    .ge("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", format2)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }


        }else if (vo.getState()==6){


            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            Calendar cal_1=Calendar.getInstance();//获取当前日期
            cal_1.add(Calendar.MONTH, -1);
            cal_1.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天
            String first = format.format(cal_1.getTime());

//            Calendar c = Calendar.getInstance();
//            c.add(Calendar.MONTH, 0);
//            c.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天
//            String strDate3 = format.format(c.getTime());


//            long day=86400000;
//            Date date = new Date();
//            long time = date.getTime();
//            Date first = DateTimeUtil.getFirstDayOfWeek(new Date());
//            Date date1 = new Date(first.getTime() - day);
//            Date date2 = new Date(first.getTime() - day*7);


            Calendar c = Calendar.getInstance();
            c.setTime(cal_1.getTime());
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");

            String format2 = format.format(c.getTime());


            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", first)
                    .ge("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .like("create_time", format2)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }



        }else if (vo.getState()==7){

            Calendar c = Calendar.getInstance();
            c.setTime(vo.getOverTime());
            c.add(Calendar.YEAR, -1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String format1 = format.format(c.getTime());
            c.setTime(vo.getBeginTime());
            c.add(Calendar.YEAR, -1);
            String format4 = format.format(c.getTime());


            //今天
            List<JwSemesterCourseUser> list1 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .gt("create_time", vo.getBeginTime())
                    .lt("create_time",vo.getOverTime())
                    .ge("state",1));
            //去年今天
            List<JwSemesterCourseUser> list2 = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .gt("create_time", format1)
                    .lt("create_time",format4)
                    .eq("state",1));
            if (list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (!list1.isEmpty()&&list2.isEmpty()){
                kqtj.setKqxssums((long)list1.size());
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else if (list1.isEmpty()&&!list2.isEmpty()){
                kqtj.setKqxssums(0L);
                kqtj.setQqxssums(0L);
                kqtj.setKqjssums(0L);
            }else {
                long sum1 = 0;
                long sum2 ;
                long sum3 = 0;
                for (JwSemesterCourseUser jwSemesterCourseUser : list1) {
                    boolean b = false;
                    for (JwSemesterCourseUser semesterCourseUser : list2) {
                        if (jwSemesterCourseUser.getCourseId().equals(semesterCourseUser.getCourseId())
                                &&jwSemesterCourseUser.getUserId().equals(semesterCourseUser.getUserId())){
                            b =true;
                            continue;
                        }
                    }
                    if (b)
                        sum3 = sum3+1;
                    else
                        sum1 = sum1+1;
                }
                sum2 = list1.size()  -sum1 -sum3;
                kqtj.setKqxssums(sum1);
                kqtj.setQqxssums(sum2);
                kqtj.setKqjssums(sum3);
            }

        }

        return kqtj;
    }

}
