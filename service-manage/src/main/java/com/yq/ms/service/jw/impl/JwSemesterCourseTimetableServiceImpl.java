package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.dto.QdxxDto;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.QdxxVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 教务-课程-时间表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
@Transactional
public class JwSemesterCourseTimetableServiceImpl extends ServiceImpl<JwSemesterCourseTimetableMapper, JwSemesterCourseTimetable> implements JwSemesterCourseTimetableService {

    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwSemesterMapper jwSemesterMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterJzpkCourseMapper jwSemesterJzpkCourseMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    OrderMapper orderMapper;
    @Resource
    JwSemesterOrganizationMapper jwSemesterOrganizationMapper;
    @Resource
    JwSemesterClassroomMapper jwSemesterClassroomMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Override
    public void add(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        Date skkssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+jwSemesterCourseTimetable.getSkkssjStr()+":00");
        Date date = DateTimeUtil.laterDateTime(jwSemesterCourseTimetable.getSksc()+jwSemesterCourseTimetable.getJgxxsj(), skkssj);
        jwSemesterCourseTimetable.setSkjssj(date);
        jwSemesterCourseTimetable.setSkjssjStr(DateTimeUtil.getStrDateTime5(date));
        Long cxsfch = jwSemesterCourseTimetableMapper.cxsfch(jwSemesterCourseTimetable);
        if (cxsfch!=null && cxsfch>0){
            throw new MyException("时间冲突");
        }
        date = DateTimeUtil.laterDateTime(jwSemesterCourseTimetable.getSksc(), skkssj);
        jwSemesterCourseTimetable.setSkkssj(skkssj);
        jwSemesterCourseTimetable.setSkjssj(date);
        jwSemesterCourseTimetable.setYear(DateTimeUtil.getYear(jwSemesterCourseTimetable.getRq()));
        jwSemesterCourseTimetable.setMonth(DateTimeUtil.getMonth(jwSemesterCourseTimetable.getRq()));
        jwSemesterCourseTimetable.setDay(DateTimeUtil.getDay(jwSemesterCourseTimetable.getRq()));
        jwSemesterCourseTimetable.setDqkc(1);
        jwSemesterCourseTimetableMapper.insert(jwSemesterCourseTimetable);
    }

    @Override
    public void qk(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        jwSemesterCourseTimetableMapper.qk(jwSemesterCourseTimetable.getId());
    }

    @Override
    public void update(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        JwSemesterCourseTimetable jwSemesterCourseTimetable1 = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseTimetable.getId());
        if (jwSemesterCourseTimetable.getCourseId()!=null){
            Long courseId = jwSemesterCourseTimetable1.getCourseId();

            jwSemesterCourseTimetable1.setCourseId(jwSemesterCourseTimetable.getCourseId());
            jwSemesterCourseTimetable1.setTeacherId(jwSemesterCourseTimetable.getTeacherId());
            jwSemesterCourseTimetableMapper.updateById(jwSemesterCourseTimetable1);

            if (courseId==null){

            }else {
                //查询之前的数量
                QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
                jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterCourseTimetable1.getSemesterId());
                jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourseTimetable1.getOrganizationId());
                jwSemesterCourseTimetableQueryWrapper.eq("course_id",courseId);
                jwSemesterCourseTimetableQueryWrapper.orderByAsc("rq","skkssj");
                List<JwSemesterCourseTimetable> jwSemesterCourseTimetables = jwSemesterCourseTimetableMapper.selectList(jwSemesterCourseTimetableQueryWrapper);
                for (int i = 0; i < jwSemesterCourseTimetables.size(); i++) {
                    JwSemesterCourseTimetable timetable1 = jwSemesterCourseTimetables.get(i);
                    timetable1.setDqkc(i+1);
                    jwSemesterCourseTimetableMapper.updateById(timetable1);
                }

                QueryWrapper<JwSemesterCourse> jwSemesterCourseQueryWrapper=new QueryWrapper<>();
                jwSemesterCourseQueryWrapper.eq("semester_id",jwSemesterCourseTimetable1.getSemesterId());
                jwSemesterCourseQueryWrapper.eq("organization_id",jwSemesterCourseTimetable1.getOrganizationId());
                jwSemesterCourseQueryWrapper.eq("course_id",courseId);
                JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectOne(jwSemesterCourseQueryWrapper);

                jwSemesterCourse.setCckc(jwSemesterCourse.getCckc()+1);
                jwSemesterCourseMapper.updateById(jwSemesterCourse);
            }
            //查询之前的数量
            QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterCourseTimetable1.getSemesterId());
            jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourseTimetable1.getOrganizationId());
            jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterCourseTimetable1.getCourseId());
            jwSemesterCourseTimetableQueryWrapper.orderByAsc("rq","skkssj");
            List<JwSemesterCourseTimetable> jwSemesterCourseTimetables = jwSemesterCourseTimetableMapper.selectList(jwSemesterCourseTimetableQueryWrapper);
            for (int i = 0; i < jwSemesterCourseTimetables.size(); i++) {
                JwSemesterCourseTimetable timetable1 = jwSemesterCourseTimetables.get(i);
                timetable1.setDqkc(i+1);
                jwSemesterCourseTimetableMapper.updateById(timetable1);
            }

            QueryWrapper<JwSemesterCourse> jwSemesterCourseQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseQueryWrapper.eq("semester_id",jwSemesterCourseTimetable1.getSemesterId());
            jwSemesterCourseQueryWrapper.eq("organization_id",jwSemesterCourseTimetable1.getOrganizationId());
            jwSemesterCourseQueryWrapper.eq("course_id",jwSemesterCourseTimetable1.getCourseId());
            JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectOne(jwSemesterCourseQueryWrapper);
            if (jwSemesterCourse.getCckc()<1){
                throw new MyException("课程已排完,不能排课");
            }
            jwSemesterCourse.setCckc(jwSemesterCourse.getCckc()-1);
            jwSemesterCourseMapper.updateById(jwSemesterCourse);
        }else{
            jwSemesterCourseTimetableMapper.qk(jwSemesterCourseTimetable.getId());

            //查询之前的数量
            QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterCourseTimetable1.getSemesterId());
            jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourseTimetable1.getOrganizationId());
            jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterCourseTimetable1.getCourseId());
            jwSemesterCourseTimetableQueryWrapper.orderByAsc("rq","skkssj");
            List<JwSemesterCourseTimetable> jwSemesterCourseTimetables = jwSemesterCourseTimetableMapper.selectList(jwSemesterCourseTimetableQueryWrapper);
            for (int i = 0; i < jwSemesterCourseTimetables.size(); i++) {
                JwSemesterCourseTimetable timetable1 = jwSemesterCourseTimetables.get(i);
                timetable1.setDqkc(i+1);
                jwSemesterCourseTimetableMapper.updateById(timetable1);
            }

            QueryWrapper<JwSemesterCourse> jwSemesterCourseQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseQueryWrapper.eq("semester_id",jwSemesterCourseTimetable1.getSemesterId());
            jwSemesterCourseQueryWrapper.eq("organization_id",jwSemesterCourseTimetable1.getOrganizationId());
            jwSemesterCourseQueryWrapper.eq("course_id",jwSemesterCourseTimetable1.getCourseId());
            JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectOne(jwSemesterCourseQueryWrapper);
            jwSemesterCourse.setCckc(jwSemesterCourse.getCckc()+1);
            jwSemesterCourseMapper.updateById(jwSemesterCourse);



        }

    }

    @Override
    public void delete(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseTimetable.getId());
        jwSemesterCourseTimetableMapper.deleteById(jwSemesterCourseTimetable.getId());
        //查询之前的数量
        QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
        jwSemesterCourseTimetableQueryWrapper.eq("semester_id",timetable.getSemesterId());
        jwSemesterCourseTimetableQueryWrapper.eq("organization_id",timetable.getOrganizationId());
        jwSemesterCourseTimetableQueryWrapper.eq("course_id",timetable.getCourseId());
        jwSemesterCourseTimetableQueryWrapper.orderByAsc("rq","skkssj");
        List<JwSemesterCourseTimetable> jwSemesterCourseTimetables = jwSemesterCourseTimetableMapper.selectList(jwSemesterCourseTimetableQueryWrapper);
        for (int i = 0; i < jwSemesterCourseTimetables.size(); i++) {
            JwSemesterCourseTimetable timetable1 = jwSemesterCourseTimetables.get(i);
            timetable1.setDqkc(i+1);
            jwSemesterCourseTimetableMapper.updateById(timetable1);
        }

        QueryWrapper<JwSemesterCourse> jwSemesterCourseQueryWrapper=new QueryWrapper<>();
        jwSemesterCourseQueryWrapper.eq("semester_id",timetable.getSemesterId());
        jwSemesterCourseQueryWrapper.eq("organization_id",timetable.getOrganizationId());
        jwSemesterCourseQueryWrapper.eq("course_id",timetable.getCourseId());
        JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectOne(jwSemesterCourseQueryWrapper);
        jwSemesterCourse.setCckc(jwSemesterCourse.getCckc()+1);
        jwSemesterCourseMapper.updateById(jwSemesterCourse);
    }
    @Override
    public List<Object> all(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourseTimetable.getSemesterId());
        Date skksrq = jwSemester.getSkksrq();
        Map<String, String> weekDate1 = DateTimeUtil.getWeekDate1();
        weekDate1.get("mondayDate");
        weekDate1.get("sundayDate");
        Date dateAfter = DateTimeUtil.getDateAfter(skksrq, (jwSemesterCourseTimetable.getDjz()-1)*7);
        List<Object> list=new ArrayList<>();
        for (int i = 1; i <8 ; i++) {
            Map<String,Object> map=new HashMap<>();

            String strDateTime3 = DateTimeUtil.getStrDateTime3(dateAfter);
            Integer zhouji = DateTimeUtil.zhouji(dateAfter);
            jwSemesterCourseTimetable.setSkkssjStr(strDateTime3);
            List<JwSemesterCourseTimetable> all = jwSemesterCourseTimetableMapper.all(jwSemesterCourseTimetable);
            map.put("date",strDateTime3);
            map.put("zhouji",zhouji);
            map.put("list",all);
            list.add(map);
            dateAfter = DateTimeUtil.getDateAfter(dateAfter, 1);
        }

        return list;
    }

    @Override
    public List<JwCourse> courseTeacher(EventDynamicsModel eventDynamicsModel) {
        List<JwSemesterCourseTimetable> jwSemesterCourseTimetables = jwSemesterCourseTimetableMapper.selectList(new QueryWrapper<JwSemesterCourseTimetable>()
                .eq("semester_id", eventDynamicsModel.getId())
                .eq("teacher_id", eventDynamicsModel.getTeacherId()));
        if (jwSemesterCourseTimetables.isEmpty())
            return null;
        List<Long> collect = jwSemesterCourseTimetables.stream().map(JwSemesterCourseTimetable::getCourseId).collect(Collectors.toList());
        List<JwCourse> courses = jwCourseMapper.selectList(new QueryWrapper<JwCourse>()
                .in("id", collect));

        for (JwCourse cours : courses) {
            BigDecimal sum =  new BigDecimal(0);
            BigDecimal j =  new BigDecimal(0);
            BigDecimal past =  new BigDecimal(0);
            BigDecimal now =  new BigDecimal(0);
            List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("semester_id", eventDynamicsModel.getId())
                    .eq("state", 1).in("course_id", collect));
            List<JwSemesterCourseUser> jwSemesterCourseUsersPast = jwSemesterCourseUserMapper.selectList(new QueryWrapper<JwSemesterCourseUser>()
                    .in("semester_id", collect)
                    .eq("state", 1).in("course_id", collect));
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
                        .eq("student_id", jwSemesterCourseUser.getStudentId()).eq("state",1)
                        .in("semester_id",collect));
                if (aLong==0){
                    cours.setAddNumber(cours.getAddNumber()+1);
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    sum = sum.add(order.getPayCash());
                }
                else{
                    cours.setRenewNumber(cours.getRenewNumber()+1);
                    Order order = orderMapper.selectById(jwSemesterCourseUser.getOrderId());
                    j = j.add(order.getPayCash());
                }
            }

            cours.setAddFee(sum);
            cours.setRenewFee(j);
        }
        return courses;
    }

    @Override
    public IPage<QdxxDto> htqdxx(QdxxVo vo) {
        vo.setRq(DateTimeUtil.getStrDateTime3(new Date()));
        IPage<QdxxDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseTimetableMapper.htqdxx(iPage,vo);
        return iPage;
    }

    @Override
    public List<Map<String,Object>> zkb(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        jwSemesterCourseTimetable.setCourseId(null);
        jwSemesterCourseTimetable.setRq(null);
        List<Map<String,Object>> zkb=new ArrayList<>();
        QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterCourseTimetable.getSemesterId());
        if (jwSemesterCourseTimetable.getOrganizationId()!=null){
            queryWrapper.eq("organization_id",jwSemesterCourseTimetable.getOrganizationId());
        }

        Long classroomId = jwSemesterCourseTimetable.getClassroomId();
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper);
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterOrganization organization = jwSemesterOrganizations.get(i);
            Organization organization1 = organizationMapper.selectById(organization.getOrganizationId());
            jwSemesterOrganizations.get(i).setOrganizationName(organization1.getName());
            QueryWrapper<JwSemesterClassroom> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",organization.getSemesterId());
            queryWrapper1.eq("organization_id",organization.getOrganizationId());
            if (classroomId!=null){
                queryWrapper1.eq("classroom_id",jwSemesterCourseTimetable.getClassroomId());
            }
            List<JwSemesterClassroom> jwSemesterClassrooms = jwSemesterClassroomMapper.selectList(queryWrapper1);
            for (int j = 0; j < jwSemesterClassrooms.size(); j++) {
                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassrooms.get(j).getClassroomId());
//                jwSemesterClassrooms.get(j).setClassroomName(jwClassroom.getName());

                JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourseTimetable.getSemesterId());
                Date skksrq = jwSemester.getSkksrq();
                Date skjsrq = jwSemester.getSkjsrq();
                Date dateAfter = skksrq;
                List<Object> list=new ArrayList<>();
                Map<String,Object> mp=new HashMap<>();
                for (int m = 1; m <365 ; m++) {
                    Map<String,Object> map=new HashMap<>();

                    String strDateTime3 = DateTimeUtil.getStrDateTime3(dateAfter);
                    Integer zhouji = DateTimeUtil.zhouji(dateAfter);
                    jwSemesterCourseTimetable.setSkkssjStr(strDateTime3);
                    jwSemesterCourseTimetable.setOrganizationId(organization.getOrganizationId());
                    jwSemesterCourseTimetable.setClassroomId(jwClassroom.getId());
                    jwSemesterCourseTimetable.setCourseId(jwSemesterCourseTimetable.getCourseId());
                    List<JwSemesterCourseTimetable> all = jwSemesterCourseTimetableMapper.all(jwSemesterCourseTimetable);
                    map.put("date",strDateTime3);
                    map.put("zhouji",zhouji);
                    map.put("list",all);

                    list.add(map);

                    dateAfter = DateTimeUtil.getDateAfter(dateAfter, 1);
                    if (dateAfter.compareTo(skjsrq)>0){
                        break;
                    }
                }
                mp.put("list",list);
                mp.put("organizationName",organization1.getName());
                mp.put("classroomName",jwClassroom.getName());
                mp.put("organizationId",organization1.getId());
                mp.put("classroomId",jwClassroom.getId());
                zkb.add(mp);
            }
//            jwSemesterOrganizations.get(i).setList(jwSemesterClassrooms);
        }
        return zkb;

    }


    @Override
    public List<Object> kckb(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        jwSemesterCourseTimetable.setRq(null);
        List<Object> zkb=new ArrayList<>();
        QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterCourseTimetable.getSemesterId());
        if (jwSemesterCourseTimetable.getOrganizationId()!=null){
            queryWrapper.eq("organization_id",jwSemesterCourseTimetable.getOrganizationId());
        }
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper);
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterOrganization organization = jwSemesterOrganizations.get(i);
            Organization organization1 = organizationMapper.selectById(organization.getOrganizationId());
            jwSemesterOrganizations.get(i).setOrganizationName(organization1.getName());
            QueryWrapper<JwSemesterClassroom> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",organization.getSemesterId());
            queryWrapper1.eq("organization_id",organization.getOrganizationId());
            if (jwSemesterCourseTimetable.getClassroomId()!=null){
                queryWrapper1.eq("classroom_id",jwSemesterCourseTimetable.getClassroomId());
            }
            List<JwSemesterClassroom> jwSemesterClassrooms = jwSemesterClassroomMapper.selectList(queryWrapper1);
            for (int j = 0; j < jwSemesterClassrooms.size(); j++) {
                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassrooms.get(j).getClassroomId());
//                jwSemesterClassrooms.get(j).setClassroomName(jwClassroom.getName());

                JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourseTimetable.getSemesterId());
                Date skksrq = jwSemester.getSkksrq();
                Date skjsrq = jwSemester.getSkjsrq();
                Date dateAfter = skksrq;
                List<Object> list=new ArrayList<>();
                Map<String,Object> mp=new HashMap<>();
                for (int m = 1; m <365 ; m++) {
                    Map<String,Object> map=new HashMap<>();

                    String strDateTime3 = DateTimeUtil.getStrDateTime3(dateAfter);
                    Integer zhouji = DateTimeUtil.zhouji(dateAfter);
                    jwSemesterCourseTimetable.setSkkssjStr(strDateTime3);
                    jwSemesterCourseTimetable.setOrganizationId(organization.getOrganizationId());
                    jwSemesterCourseTimetable.setClassroomId(jwClassroom.getId());
                    jwSemesterCourseTimetable.setCourseId(jwSemesterCourseTimetable.getCourseId());
                    List<JwSemesterCourseTimetable> all = jwSemesterCourseTimetableMapper.all(jwSemesterCourseTimetable);
                    map.put("date",strDateTime3);
                    map.put("zhouji",zhouji);
                    map.put("list",all);
                    if (all==null || all.size()==0){

                    }else {
                        zkb.add(map);
                    }


                    dateAfter = DateTimeUtil.getDateAfter(dateAfter, 1);
                    if (dateAfter.compareTo(skjsrq)>0){
                        break;
                    }
                }
//                mp.put("list",list);
//                mp.put("organizationName",organization1.getName());
//                mp.put("classroomName",jwClassroom.getName());
//                zkb.add(mp);
            }
//            jwSemesterOrganizations.get(i).setList(jwSemesterClassrooms);
        }
        return zkb;

    }


    @Override
    public List<Object> jskb(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        jwSemesterCourseTimetable.setRq(null);
        jwSemesterCourseTimetable.setCourseId(null);
        List<Object> zkb=new ArrayList<>();
        QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterCourseTimetable.getSemesterId());
        if (jwSemesterCourseTimetable.getOrganizationId()!=null){
            queryWrapper.eq("organization_id",jwSemesterCourseTimetable.getOrganizationId());
        }
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper);
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterOrganization organization = jwSemesterOrganizations.get(i);
            Organization organization1 = organizationMapper.selectById(organization.getOrganizationId());
            jwSemesterOrganizations.get(i).setOrganizationName(organization1.getName());
            QueryWrapper<JwSemesterClassroom> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",organization.getSemesterId());
            queryWrapper1.eq("organization_id",organization.getOrganizationId());
            if (jwSemesterCourseTimetable.getClassroomId()!=null){
                queryWrapper1.eq("classroom_id",jwSemesterCourseTimetable.getClassroomId());
            }
            List<JwSemesterClassroom> jwSemesterClassrooms = jwSemesterClassroomMapper.selectList(queryWrapper1);
            for (int j = 0; j < jwSemesterClassrooms.size(); j++) {
                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassrooms.get(j).getClassroomId());
//                jwSemesterClassrooms.get(j).setClassroomName(jwClassroom.getName());

                JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourseTimetable.getSemesterId());
                Date skksrq = jwSemester.getSkksrq();
                Date skjsrq = jwSemester.getSkjsrq();
                Date dateAfter = skksrq;
                List<Object> list=new ArrayList<>();
                Map<String,Object> mp=new HashMap<>();
                for (int m = 1; m <365 ; m++) {
                    Map<String,Object> map=new HashMap<>();

                    String strDateTime3 = DateTimeUtil.getStrDateTime3(dateAfter);
                    Integer zhouji = DateTimeUtil.zhouji(dateAfter);
                    jwSemesterCourseTimetable.setSkkssjStr(strDateTime3);
                    jwSemesterCourseTimetable.setOrganizationId(organization.getOrganizationId());
                    jwSemesterCourseTimetable.setClassroomId(jwClassroom.getId());
                    jwSemesterCourseTimetable.setCourseId(jwSemesterCourseTimetable.getCourseId());
                    List<JwSemesterCourseTimetable> all = jwSemesterCourseTimetableMapper.all(jwSemesterCourseTimetable);
                    map.put("date",strDateTime3);
                    map.put("zhouji",zhouji);
                    map.put("list",all);

                    if (all==null || all.size()==0){

                    }else {
                        zkb.add(map);
                    }


                    dateAfter = DateTimeUtil.getDateAfter(dateAfter, 1);
                    if (dateAfter.compareTo(skjsrq)>0){
                        break;
                    }
                }
//                mp.put("list",list);
//                mp.put("organizationName",organization1.getName());
//                mp.put("classroomName",jwClassroom.getName());
//                zkb.add(mp);
            }
//            jwSemesterOrganizations.get(i).setList(jwSemesterClassrooms);
        }
        return zkb;

    }


    @Override
    public List<Object> rqkb(JwSemesterCourseTimetable jwSemesterCourseTimetable) {
        jwSemesterCourseTimetable.setClassroomId(null);
        jwSemesterCourseTimetable.setCourseId(null);
        List<Object> zkb=new ArrayList<>();
        QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterCourseTimetable.getSemesterId());
        if (jwSemesterCourseTimetable.getOrganizationId()!=null){
            queryWrapper.eq("organization_id",jwSemesterCourseTimetable.getOrganizationId());
        }
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper);
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterOrganization organization = jwSemesterOrganizations.get(i);
            Organization organization1 = organizationMapper.selectById(organization.getOrganizationId());
            jwSemesterOrganizations.get(i).setOrganizationName(organization1.getName());
            QueryWrapper<JwSemesterClassroom> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",organization.getSemesterId());
            queryWrapper1.eq("organization_id",organization.getOrganizationId());
            if (jwSemesterCourseTimetable.getClassroomId()!=null){
                queryWrapper1.eq("classroom_id",jwSemesterCourseTimetable.getClassroomId());
            }
            List<JwSemesterClassroom> jwSemesterClassrooms = jwSemesterClassroomMapper.selectList(queryWrapper1);
            for (int j = 0; j < jwSemesterClassrooms.size(); j++) {
                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassrooms.get(j).getClassroomId());
//                jwSemesterClassrooms.get(j).setClassroomName(jwClassroom.getName());

                JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourseTimetable.getSemesterId());
                Date skksrq = jwSemester.getSkksrq();
                Date skjsrq = jwSemester.getSkjsrq();
                Date dateAfter = skksrq;
                List<Object> list=new ArrayList<>();
                Map<String,Object> mp=new HashMap<>();
                for (int m = 1; m <365 ; m++) {
                    Map<String,Object> map=new HashMap<>();

                    String strDateTime3 = DateTimeUtil.getStrDateTime3(dateAfter);
                    Integer zhouji = DateTimeUtil.zhouji(dateAfter);
                    jwSemesterCourseTimetable.setSkkssjStr(strDateTime3);
                    jwSemesterCourseTimetable.setOrganizationId(organization.getOrganizationId());
                    jwSemesterCourseTimetable.setClassroomId(jwClassroom.getId());
                    jwSemesterCourseTimetable.setCourseId(jwSemesterCourseTimetable.getCourseId());
                    List<JwSemesterCourseTimetable> all = jwSemesterCourseTimetableMapper.all(jwSemesterCourseTimetable);
                    map.put("date",strDateTime3);
                    map.put("zhouji",zhouji);
                    map.put("classroomName",jwClassroom.getName());
                    map.put("list",all);

                    if (all==null || all.size()==0){

                    }else {
                        zkb.add(map);
                    }


                    dateAfter = DateTimeUtil.getDateAfter(dateAfter, 1);
                    if (dateAfter.compareTo(skjsrq)>0){
                        break;
                    }
                }
//                mp.put("list",list);
//                mp.put("organizationName",organization1.getName());
//                mp.put("classroomName",jwClassroom.getName());
//                zkb.add(mp);
            }
//            jwSemesterOrganizations.get(i).setList(jwSemesterClassrooms);
        }
        return zkb;

    }
}
