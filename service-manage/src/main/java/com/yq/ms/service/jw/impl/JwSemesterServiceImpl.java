package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.dto.CxbkkcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.jw.JwSemesterCourseBkService;
import com.yq.ms.service.jw.JwSemesterService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 教务-学期信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Service
@Transactional
public class JwSemesterServiceImpl extends ServiceImpl<JwSemesterMapper, JwSemester> implements JwSemesterService {

    @Resource
    JwSemesterMapper jwSemesterMapper;
    @Resource
    JwSemesterOrganizationMapper jwSemesterOrganizationMapper;
    @Resource
    JwSemesterClassroomMapper jwSemesterClassroomMapper;
    @Resource
    JwClassroomWeeklyDayMapper jwClassroomWeeklyDayMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Resource
    JwSemesterFestivalMapper jwSemesterFestivalMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwFestivalMapper jwFestivalMapper;
    @Resource
    JwSemesterJzpkCourseMapper jwSemesterJzpkCourseMapper;
    @Resource
    JwSemesterCourseBkService jwSemesterCourseBkService;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwSemesterCourseBkMapper jwSemesterCourseBkMapper;
    @Resource
    JwSemesterCourseBkStudentMapper jwSemesterCourseBkStudentMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Override
    public Long add(JwSemester jwSemester) {
        jwSemester.setState(0);
        jwSemester.setKbzt(0);
        jwSemester.setType(1);
        jwSemesterMapper.insert(jwSemester);
        for (int i = 0; i < jwSemester.getList().size(); i++) {
            JwSemesterOrganization jwSemesterOrganization = jwSemester.getList().get(i);
            jwSemesterOrganization.setSemesterId(jwSemester.getId());
            jwSemesterOrganization.setName(jwSemester.getName());
            jwSemesterOrganization.setCreateUserId(jwSemester.getCreateUserId());
            jwSemesterOrganizationMapper.insert(jwSemesterOrganization);
            for (int j = 0; j < jwSemesterOrganization.getList().size(); j++) {
                JwSemesterClassroom jwSemesterClassroom = jwSemesterOrganization.getList().get(j);
                jwSemesterClassroom.setSemesterId(jwSemester.getId());
                jwSemesterClassroom.setOrganizationId(jwSemesterOrganization.getOrganizationId());
                jwSemesterClassroom.setCreateUserId(jwSemester.getCreateUserId());
                jwSemesterClassroom.setState(0);
                jwSemesterClassroomMapper.insert(jwSemesterClassroom);

                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassroom.getClassroomId());
                QueryWrapper<JwClassroomWeeklyDay> queryWrapper1=new QueryWrapper<>();
                queryWrapper1.eq("classroom_id",jwSemesterClassroom.getClassroomId());
                queryWrapper1.isNull("skkssj");
                boolean exists1 = jwClassroomWeeklyDayMapper.exists(queryWrapper1);
                if (exists1){
                    throw new MyException(jwClassroom.getName()+"的时间段信息未完善,不能添加");
                }
            }
        }

        if (jwSemester.getJjrs()!=null){
            for (int i = 0; i < jwSemester.getJjrs().size(); i++) {
                JwSemesterFestival jwSemesterFestival = jwSemester.getJjrs().get(i);
                jwSemesterFestival.setSemesterId(jwSemester.getId());
                jwSemesterFestivalMapper.insert(jwSemesterFestival);
            }
        }
        return jwSemester.getId();
    }


    @Override
    public void jzpk(JwSemester jwSemester) {

        JwSemester jwSemester1 = jwSemesterMapper.selectById(jwSemester.getSemesterId());

        if(jwSemester1==null){
            throw new MyException("参数错误");
        }
        if (jwSemester1.getPkwc()==0){
            throw new MyException("操作失败:不能重复集中排课");
        }
        jwSemester.setId(null);
        jwSemester.setState(0);
        jwSemester.setKbzt(0);
        jwSemester.setPkwc(0);
        jwSemester.setType(2);
        jwSemesterMapper.insert(jwSemester);

        jwSemester1.setPkwc(0);
        jwSemesterMapper.updateById(jwSemester1);

        List<JwSemesterCourse> jwSemesterCourses=new ArrayList<>();

        JwSemesterCourse jwSemesterCourse=new JwSemesterCourse();
        jwSemesterCourse.setSemesterId(jwSemester.getSemesterId());
        List<Organization> all = jwSemesterCourseMapper.all(jwSemesterCourse);
        for (int i = 0; i < all.size(); i++) {
            Organization organization = all.get(i);
            JwSemesterOrganization jwSemesterOrganization =new JwSemesterOrganization();
            jwSemesterOrganization.setSemesterId(jwSemester.getId());
            jwSemesterOrganization.setName(jwSemester.getName());
            jwSemesterOrganization.setCreateUserId(jwSemester.getCreateUserId());
            jwSemesterOrganization.setOrganizationId(organization.getId());
            jwSemesterOrganizationMapper.insert(jwSemesterOrganization);

            JwSemesterClassroom classroom=new JwSemesterClassroom();
            classroom.setSemesterId(jwSemester.getSemesterId());
            classroom.setOrganizationId(jwSemesterOrganization.getOrganizationId());
            List<JwSemesterClassroom> all1 = jwSemesterClassroomMapper.all(classroom);
            for (int j = 0; j < all1.size(); j++) {

                JwSemesterClassroom jwSemesterClassroom=new JwSemesterClassroom();
                jwSemesterClassroom.setSemesterId(jwSemesterOrganization.getSemesterId());
                jwSemesterClassroom.setOrganizationId(jwSemesterOrganization.getOrganizationId());
                jwSemesterClassroom.setClassroomId(all1.get(j).getClassroomId());
                jwSemesterClassroom.setCreateUserId(jwSemester.getCreateUserId());
                jwSemesterClassroom.setState(0);
                jwSemesterClassroomMapper.insert(jwSemesterClassroom);

                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassroom.getClassroomId());
                QueryWrapper<JwClassroomWeeklyDay> queryWrapper1=new QueryWrapper<>();
                queryWrapper1.eq("classroom_id",jwSemesterClassroom.getClassroomId());
                queryWrapper1.isNull("skkssj");
                boolean exists1 = jwClassroomWeeklyDayMapper.exists(queryWrapper1);
                if (exists1){
                    throw new MyException(jwClassroom.getName()+"的时间段信息未完善,不能添加");
                }
            }
            jwSemesterCourse.setOrganizationId(organization.getId());
            List<JwSemesterCourse> cckc = jwSemesterCourseMapper.cckc(jwSemesterCourse);
            for (int j = 0; j < cckc.size(); j++) {
                JwSemesterCourse jwSemesterCourse1 = cckc.get(j);
                JwSemesterJzpkCourse jwSemesterJzpkCourse=new JwSemesterJzpkCourse();
                jwSemesterJzpkCourse.setSemesterParentId(jwSemester.getSemesterId());
                jwSemesterJzpkCourse.setSemesterId(jwSemester.getId());
                jwSemesterJzpkCourse.setOrganizationId(organization.getId());
                jwSemesterJzpkCourse.setCourseId(jwSemesterCourse1.getCourseId());
                jwSemesterJzpkCourse.setZkc(jwSemesterCourse1.getZkc());
                jwSemesterJzpkCourse.setYpkc(0);
                jwSemesterJzpkCourse.setYpkcfj(jwSemesterCourse1.getZkc()-jwSemesterCourse1.getCckc());
                jwSemesterJzpkCourseMapper.insert(jwSemesterJzpkCourse);

                jwSemesterCourse1.setId(null);
                jwSemesterCourse1.setSemesterId(jwSemester.getId());
                jwSemesterCourse1.setZkc(jwSemesterCourse1.getCckc());
                jwSemesterCourse1.setCckc(0);
                jwSemesterCourseMapper.insert(jwSemesterCourse1);
                jwSemesterCourses.add(jwSemesterCourse1);
            }
        }
        List<JwFestival> festivals=new ArrayList<>();
        if (jwSemester.getJjrsz()==0){
            for (int j = 0; j < jwSemester.getJjrs().size(); j++) {
                JwSemesterFestival jwSemesterFestival = jwSemester.getJjrs().get(j);
                jwSemesterFestival.setSemesterId(jwSemester.getId());
                jwSemesterFestivalMapper.insert(jwSemesterFestival);

                JwFestival festival = jwFestivalMapper.selectById(jwSemesterFestival.getFestivalId());
                festivals.add(festival);
            }
        }

        Date skksrq = jwSemester.getSkksrq();
        Date skjsrq = jwSemester.getSkjsrq();
        while (true){
            Integer tg=0;
            for (int i = 0; i < festivals.size(); i++) {
                JwFestival festival = festivals.get(i);
                if (DateTimeUtil.getStrDateTime3(festival.getRq()).equals(DateTimeUtil.getStrDateTime3(skksrq))){
                    tg=1;
                    break;
                }
            }
            Integer zhouji = DateTimeUtil.zhouji(skksrq);
            if (zhouji==0){
                zhouji=7;
            }
            QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",jwSemester.getSemesterId());
            queryWrapper1.eq("sksj_number",zhouji);
            List<JwSemesterClassroomCourse> jwSemesterClassroomCourses1 = jwSemesterClassroomCourseMapper.selectList(queryWrapper1);
            for (int i = 0; i < jwSemesterClassroomCourses1.size(); i++) {
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourses1.get(i);

                JwSemesterCourseTimetable jwSemesterCourseTimetable=new JwSemesterCourseTimetable();
                jwSemesterCourseTimetable.setSemesterId(jwSemester.getId());
                jwSemesterCourseTimetable.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
                jwSemesterCourseTimetable.setClassroomId(jwSemesterClassroomCourse.getClassroomId());
                jwSemesterCourseTimetable.setWeeklyDayId(jwSemesterClassroomCourse.getWeeklyDayId());
                jwSemesterCourseTimetable.setSksjNumber(jwSemesterClassroomCourse.getSksjNumber());
                jwSemesterCourseTimetable.setSkkssj(jwSemesterClassroomCourse.getSkkssj());
                jwSemesterCourseTimetable.setSkjssj(jwSemesterClassroomCourse.getSkjssj());
                jwSemesterCourseTimetable.setSksc(jwSemesterClassroomCourse.getSksc());
                jwSemesterCourseTimetable.setJgxxsj(jwSemesterClassroomCourse.getJgxxsj());
                jwSemesterCourseTimetable.setRq(skksrq);
                jwSemesterCourseTimetable.setYear(DateTimeUtil.getYear(skksrq));
                jwSemesterCourseTimetable.setMonth(DateTimeUtil.getMonth(skksrq));
                jwSemesterCourseTimetable.setDay(DateTimeUtil.getDay(skksrq));
                if (tg==0 || jwSemester.getJjrsz()==1){
                    jwSemesterCourseTimetable.setCourseId(jwSemesterClassroomCourse.getCourseId());
                    jwSemesterCourseTimetable.setTeacherId(jwSemesterClassroomCourse.getTeacherId());
                    //查询之前的数量
                    QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
                    jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemester.getId());
                    jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
                    jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
                    Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);

                    JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());
                    if (course!=null && aLong.intValue()>course.getKccs()){
                        continue;
                    }
                    jwSemesterCourseTimetable.setDqkc(aLong.intValue()+1);
                }else {
                    jwSemesterCourseTimetable.setDqkc(1);
                }

                jwSemesterCourseTimetableMapper.insert(jwSemesterCourseTimetable);
            }
            skksrq = DateTimeUtil.getDateAfter(skksrq, 1);
            if (skksrq.compareTo(skjsrq)==1){
                break;
            }

        }

        for (int i = 0; i < jwSemesterCourses.size(); i++) {
            JwSemesterCourse jwSemesterCourse1 = jwSemesterCourses.get(i);

            QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemester.getId());
            jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourse1.getOrganizationId());
            jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterCourse1.getCourseId());
            Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);
            jwSemesterCourse1.setCckc(jwSemesterCourse1.getZkc().intValue()-aLong.intValue());
            jwSemesterCourseMapper.updateById(jwSemesterCourse1);
        }
    }

    @Override
    public void bkscpk(JwSemester jwSemester) {

        JwSemester jwSemester1 = jwSemesterMapper.selectById(jwSemester.getSemesterId());
        if(jwSemester1==null){
            throw new MyException("参数错误");
        }
        QueryWrapper<JwSemester> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemester.getSemesterId());
        queryWrapper.eq("type",3);
        boolean exists = jwSemesterMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("操作失败:已经生成补课信息");
        }

        jwSemester.setState(0);
        jwSemester.setKbzt(0);
        jwSemester.setPkwc(0);
        jwSemester.setType(3);
        jwSemesterMapper.insert(jwSemester);

        jwSemester1.setPkwc(0);
        jwSemesterMapper.updateById(jwSemester1);

        List<JwSemesterCourse> jwSemesterCourses=new ArrayList<>();

        JwSemesterCourse jwSemesterCourse=new JwSemesterCourse();
        jwSemesterCourse.setSemesterId(jwSemester.getSemesterId());
//        List<Organization> all = jwSemesterCourseMapper.all(jwSemesterCourse);
        JwSemesterCourseBk jwSemesterCourseBk=new JwSemesterCourseBk();
        jwSemesterCourseBk.setSemesterId(jwSemester.getSemesterId());
        List<CxbkkcDto> cxbkkcDtos = jwSemesterCourseBkService.cxbkjg(jwSemesterCourseBk);
        for (int i = 0; i < cxbkkcDtos.size(); i++) {
            CxbkkcDto organization = cxbkkcDtos.get(i);
            JwSemesterOrganization jwSemesterOrganization =new JwSemesterOrganization();
            jwSemesterOrganization.setSemesterId(jwSemester.getId());
            jwSemesterOrganization.setName(jwSemester.getName());
            jwSemesterOrganization.setCreateUserId(jwSemester.getCreateUserId());
            jwSemesterOrganization.setOrganizationId(organization.getId());
            jwSemesterOrganizationMapper.insert(jwSemesterOrganization);

            JwSemesterClassroom classroom=new JwSemesterClassroom();
            classroom.setSemesterId(jwSemester.getSemesterId());
            classroom.setOrganizationId(jwSemesterOrganization.getOrganizationId());
            List<JwSemesterClassroom> all1 = jwSemesterClassroomMapper.all(classroom);
            for (int j = 0; j < all1.size(); j++) {

                JwSemesterClassroom jwSemesterClassroom=new JwSemesterClassroom();
                jwSemesterClassroom.setSemesterId(jwSemesterOrganization.getSemesterId());
                jwSemesterClassroom.setOrganizationId(jwSemesterOrganization.getOrganizationId());
                jwSemesterClassroom.setClassroomId(all1.get(j).getClassroomId());
                jwSemesterClassroom.setCreateUserId(jwSemester.getCreateUserId());
                jwSemesterClassroom.setState(0);
                jwSemesterClassroomMapper.insert(jwSemesterClassroom);

                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassroom.getClassroomId());
                QueryWrapper<JwClassroomWeeklyDay> queryWrapper1=new QueryWrapper<>();
                queryWrapper1.eq("classroom_id",jwSemesterClassroom.getClassroomId());
                queryWrapper1.isNull("skkssj");
                boolean exists1 = jwClassroomWeeklyDayMapper.exists(queryWrapper1);
                if (exists1){
                    throw new MyException(jwClassroom.getName()+"的时间段信息未完善,不能添加");
                }
            }
            jwSemesterCourse.setOrganizationId(organization.getId());
            List<JwSemesterCourse> cckc = jwSemesterCourseMapper.cckc(jwSemesterCourse);
            for (int j = 0; j < cckc.size(); j++) {
                JwSemesterCourse jwSemesterCourse1 = cckc.get(j);
                JwSemesterJzpkCourse jwSemesterJzpkCourse=new JwSemesterJzpkCourse();
                jwSemesterJzpkCourse.setSemesterParentId(jwSemester.getSemesterId());
                jwSemesterJzpkCourse.setSemesterId(jwSemester.getId());
                jwSemesterJzpkCourse.setOrganizationId(organization.getId());
                jwSemesterJzpkCourse.setCourseId(jwSemesterCourse1.getCourseId());
                jwSemesterJzpkCourse.setZkc(jwSemesterCourse1.getZkc());
                jwSemesterJzpkCourse.setYpkc(0);
                jwSemesterJzpkCourse.setYpkcfj(jwSemesterCourse1.getZkc()-jwSemesterCourse1.getCckc());
                jwSemesterJzpkCourseMapper.insert(jwSemesterJzpkCourse);

                jwSemesterCourse1.setId(null);
                jwSemesterCourse1.setSemesterId(jwSemester.getId());
                jwSemesterCourse1.setZkc(jwSemesterCourse1.getCckc());
                jwSemesterCourse1.setCckc(0);
                jwSemesterCourseMapper.insert(jwSemesterCourse1);
                jwSemesterCourses.add(jwSemesterCourse1);
            }
        }
        List<JwFestival> festivals=new ArrayList<>();
        if (jwSemester.getJjrsz()==0){
            for (int j = 0; j < jwSemester.getJjrs().size(); j++) {
                JwSemesterFestival jwSemesterFestival = jwSemester.getJjrs().get(j);
                jwSemesterFestival.setSemesterId(jwSemester.getId());
                jwSemesterFestivalMapper.insert(jwSemesterFestival);

                JwFestival festival = jwFestivalMapper.selectById(jwSemesterFestival.getFestivalId());
                festivals.add(festival);
            }
        }

        Date skksrq = jwSemester.getSkksrq();
        Date skjsrq = jwSemester.getSkjsrq();
        while (true){
            Integer tg=0;
            for (int i = 0; i < festivals.size(); i++) {
                JwFestival festival = festivals.get(i);
                if (DateTimeUtil.getStrDateTime3(festival.getRq()).equals(DateTimeUtil.getStrDateTime3(skksrq))){
                    tg=1;
                    break;
                }
            }
            Integer zhouji = DateTimeUtil.zhouji(skksrq);
            if (zhouji==0){
                zhouji=7;
            }
            QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",jwSemester.getSemesterId());
            queryWrapper1.eq("sksj_number",zhouji);
            List<JwSemesterClassroomCourse> jwSemesterClassroomCourses1 = jwSemesterClassroomCourseMapper.selectList(queryWrapper1);
            for (int i = 0; i < jwSemesterClassroomCourses1.size(); i++) {
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourses1.get(i);

                JwSemesterCourseTimetable jwSemesterCourseTimetable=new JwSemesterCourseTimetable();
                jwSemesterCourseTimetable.setSemesterId(jwSemester.getId());
                jwSemesterCourseTimetable.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
                jwSemesterCourseTimetable.setClassroomId(jwSemesterClassroomCourse.getClassroomId());
                jwSemesterCourseTimetable.setWeeklyDayId(jwSemesterClassroomCourse.getWeeklyDayId());
                jwSemesterCourseTimetable.setSksjNumber(jwSemesterClassroomCourse.getSksjNumber());
                jwSemesterCourseTimetable.setSkkssj(jwSemesterClassroomCourse.getSkkssj());
                jwSemesterCourseTimetable.setSkjssj(jwSemesterClassroomCourse.getSkjssj());
                jwSemesterCourseTimetable.setSksc(jwSemesterClassroomCourse.getSksc());
                jwSemesterCourseTimetable.setJgxxsj(jwSemesterClassroomCourse.getJgxxsj());
                jwSemesterCourseTimetable.setRq(skksrq);
                jwSemesterCourseTimetable.setYear(DateTimeUtil.getYear(skksrq));
                jwSemesterCourseTimetable.setMonth(DateTimeUtil.getMonth(skksrq));
                jwSemesterCourseTimetable.setDay(DateTimeUtil.getDay(skksrq));
                if (tg==0 || jwSemester.getJjrsz()==1){
                    jwSemesterCourseTimetable.setCourseId(jwSemesterClassroomCourse.getCourseId());
                    jwSemesterCourseTimetable.setTeacherId(jwSemesterClassroomCourse.getTeacherId());
                    //查询之前的数量
                    QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
                    jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemester.getId());
                    jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
                    jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
                    Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);

                    JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());
                    if (course!=null && aLong.intValue()>course.getKccs()){
                        continue;
                    }
                    jwSemesterCourseTimetable.setDqkc(aLong.intValue()+1);
                }else {
                    jwSemesterCourseTimetable.setDqkc(1);
                }

                jwSemesterCourseTimetableMapper.insert(jwSemesterCourseTimetable);
            }
            skksrq = DateTimeUtil.getDateAfter(skksrq, 1);
            if (skksrq.compareTo(skjsrq)==1){
                break;
            }

        }

        for (int i = 0; i < jwSemesterCourses.size(); i++) {
            JwSemesterCourse jwSemesterCourse1 = jwSemesterCourses.get(i);

            QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemester.getId());
            jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourse1.getOrganizationId());
            jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterCourse1.getCourseId());
            Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);
            jwSemesterCourse1.setCckc(jwSemesterCourse1.getZkc().intValue()-aLong.intValue());
            jwSemesterCourseMapper.updateById(jwSemesterCourse1);
        }

        //写入补课课程
        List<JwSemesterCourseBk> bkkcs = jwSemester.getBkkcs();
        for (int i = 0; i < bkkcs.size(); i++) {
            JwSemesterCourseBk bk = bkkcs.get(i);
            bk.setXxqId(jwSemester.getId());
            jwSemesterCourseBkMapper.insert(bk);
            if (bk.getState()==1){
                List<JwSemesterCourseBkStudent> cxbkxy = jwSemesterCourseBkStudentMapper.cxbkxy(bk);
                for (int j = 0; j < cxbkxy.size(); j++) {
                    JwSemesterCourseBkStudent jwSemesterCourseBkStudent = cxbkxy.get(i);
                    jwSemesterCourseBkStudent.setBkId(bk.getId());
                    jwSemesterCourseBkStudent.setType(1);
                    jwSemesterCourseBkStudentMapper.insert(jwSemesterCourseBkStudent);
                }
            }
        }
        //写入补课学员

    }

    @Override
    public void update(JwSemester jwSemester) {

    }

    @Override
    public void delete(JwSemester jwSemester) {
        jwSemesterOrganizationMapper.deletexx(jwSemester.getSemesterId(),jwSemester.getOrganizationId());
        jwSemesterClassroomMapper.deletexx(jwSemester.getSemesterId(),jwSemester.getOrganizationId());
    }

    @Override
    public void sckbbmz(JwSemester jwSemester) {
        JwSemester jwSemester1 = jwSemesterMapper.selectById(jwSemester.getId());
        jwSemester1.setState(1);
        jwSemester1.setBmksrq(jwSemester.getBmksrq());
        jwSemester1.setBmjsrq(jwSemester.getBmjsrq());
        jwSemesterMapper.updateById(jwSemester1);
    }

    @Override
    public IPage<JwSemester> page(PageVo pageVo) {
        IPage<JwSemester> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        jwSemesterMapper.page(iPage,pageVo);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            JwSemester jwSemester = iPage.getRecords().get(i);
            Organization organization = organizationMapper.selectById(iPage.getRecords().get(i).getOrganizationId());
            iPage.getRecords().get(i).setOrganizationName(organization.getName());
            if (jwSemester.getState()==0){
                continue;
            }else {
//                if ((jwSemester.getBmksrq().compareTo(new Date())<1 && jwSemester.getBmjsrq().compareTo(new Date())>-1) || jwSemester.getSkksrq()==null){
//                    iPage.getRecords().get(i).setState(1);
//                } else if (jwSemester.getSkksrq().compareTo(new Date())<1 && jwSemester.getSkjsrq().compareTo(new Date())>-1) {
//                    iPage.getRecords().get(i).setState(2);
//                }else if(jwSemester.getSkjsrq().compareTo(new Date())==-1){
//                    iPage.getRecords().get(i).setState(3);
//                }
                if(jwSemester.getSkjsrq()!=null &&jwSemester.getSkjsrq().compareTo(new Date())==-1){
                    iPage.getRecords().get(i).setState(3);
                }
            }
        }
        return iPage;
    }

    @Override
    public void sckbpk(JwSemester jwSemester) {
        JwSemester jwSemester1 = jwSemesterMapper.selectById(jwSemester.getId());
        if (jwSemester1.getKbzt()==1){
            throw new MyException("请不要重复生成课表");
        }
        if (jwSemester.getSkksrq().compareTo(jwSemester.getSkjsrq())>-1){
            throw new MyException("上课开始时间和结束时间错误");
        }
        jwSemester1.setSkksrq(jwSemester.getSkksrq());
        jwSemester1.setSkjsrq(jwSemester.getSkjsrq());
        jwSemester1.setJjrsz(jwSemester.getJjrsz());
        jwSemester1.setKbzt(1);
        jwSemester1.setPkwc(1);
        jwSemester1.setState(2);
        jwSemesterMapper.updateById(jwSemester1);

        List<JwFestival> festivals=new ArrayList<>();
        if (jwSemester1.getJjrsz()==0){
            for (int j = 0; j < jwSemester.getJjrs().size(); j++) {
                JwSemesterFestival jwSemesterFestival = jwSemester.getJjrs().get(j);
                jwSemesterFestival.setSemesterId(jwSemester.getId());
                jwSemesterFestivalMapper.insert(jwSemesterFestival);

                JwFestival festival = jwFestivalMapper.selectById(jwSemesterFestival.getFestivalId());
                festivals.add(festival);
            }
        }
        //写入课程
        QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemester.getId());
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper);
        if (jwSemesterOrganizations.size()==0){
            throw new MyException("排课失败");
        }
        List<JwSemesterCourse> jwSemesterCourses=new ArrayList<>();
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterClassroomCourse jwSemesterClassroomCourse=new JwSemesterClassroomCourse();
            jwSemesterClassroomCourse.setSemesterId(jwSemester.getId());
            jwSemesterClassroomCourse.setOrganizationId(jwSemesterOrganizations.get(i).getOrganizationId());
            List<JwCourse> cxkc = jwSemesterClassroomCourseMapper.cxkc(jwSemesterClassroomCourse);
            for (int j = 0; j < cxkc.size(); j++) {
                JwSemesterCourse jwSemesterCourse=new JwSemesterCourse();
                jwSemesterCourse.setSemesterId(jwSemester.getId());
                jwSemesterCourse.setOrganizationId(jwSemesterOrganizations.get(i).getOrganizationId());
                jwSemesterCourse.setCourseId(cxkc.get(j).getId());
                jwSemesterCourse.setZkc(cxkc.get(j).getKccs());
                jwSemesterCourse.setName(cxkc.get(j).getName());
                jwSemesterCourse.setDqkc(1);
                jwSemesterCourse.setCckc(0);
                jwSemesterCourseMapper.insert(jwSemesterCourse);
                jwSemesterCourses.add(jwSemesterCourse);
            }
        }


        //排课
        Date skksrq = jwSemester1.getSkksrq();
        Date skjsrq = jwSemester1.getSkjsrq();
        while (true){
            Integer tg=0;
            for (int i = 0; i < festivals.size(); i++) {
                JwFestival festival = festivals.get(i);
                if (DateTimeUtil.getStrDateTime3(festival.getRq()).equals(DateTimeUtil.getStrDateTime3(skksrq))){
                    tg=1;
                    break;
                }
            }
            Integer zhouji = DateTimeUtil.zhouji(skksrq);
            if (zhouji==0){
                zhouji=7;
            }
            QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",jwSemester.getId());
            queryWrapper1.eq("sksj_number",zhouji);
            List<JwSemesterClassroomCourse> jwSemesterClassroomCourses1 = jwSemesterClassroomCourseMapper.selectList(queryWrapper1);
            for (int i = 0; i < jwSemesterClassroomCourses1.size(); i++) {
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourses1.get(i);

                JwSemesterCourseTimetable jwSemesterCourseTimetable=new JwSemesterCourseTimetable();
                jwSemesterCourseTimetable.setSemesterId(jwSemesterClassroomCourse.getSemesterId());
                jwSemesterCourseTimetable.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
                jwSemesterCourseTimetable.setClassroomId(jwSemesterClassroomCourse.getClassroomId());
                jwSemesterCourseTimetable.setWeeklyDayId(jwSemesterClassroomCourse.getWeeklyDayId());
                jwSemesterCourseTimetable.setSksjNumber(jwSemesterClassroomCourse.getSksjNumber());
                jwSemesterCourseTimetable.setSkkssj(jwSemesterClassroomCourse.getSkkssj());
                jwSemesterCourseTimetable.setSkjssj(jwSemesterClassroomCourse.getSkjssj());
                jwSemesterCourseTimetable.setSksc(jwSemesterClassroomCourse.getSksc());
                jwSemesterCourseTimetable.setJgxxsj(jwSemesterClassroomCourse.getJgxxsj());
                jwSemesterCourseTimetable.setRq(skksrq);
                jwSemesterCourseTimetable.setYear(DateTimeUtil.getYear(skksrq));
                jwSemesterCourseTimetable.setMonth(DateTimeUtil.getMonth(skksrq));
                jwSemesterCourseTimetable.setDay(DateTimeUtil.getDay(skksrq));
                if (tg==0 || jwSemester1.getJjrsz()==1){
                    jwSemesterCourseTimetable.setCourseId(jwSemesterClassroomCourse.getCourseId());
                    jwSemesterCourseTimetable.setTeacherId(jwSemesterClassroomCourse.getTeacherId());
                    //查询之前的数量
                    QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
                    jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
                    jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
                    jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
                    Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);

                    //查询课程的总数量
                    JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());
                    if (course!=null && aLong.intValue()>=course.getKccs()){
                        continue;
                    }
                    jwSemesterCourseTimetable.setDqkc(aLong.intValue()+1);
                }else {
                    jwSemesterCourseTimetable.setDqkc(1);
                }

                jwSemesterCourseTimetableMapper.insert(jwSemesterCourseTimetable);
            }
            skksrq = DateTimeUtil.getDateAfter(skksrq, 1);
            if (skksrq.compareTo(skjsrq)==1){
                break;
            }

        }
        Integer pkwc=0;
        for (int i = 0; i < jwSemesterCourses.size(); i++) {
            JwSemesterCourse jwSemesterCourse = jwSemesterCourses.get(i);
            //查询之前的数量
            QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterCourse.getSemesterId());
            jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourse.getOrganizationId());
            jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterCourse.getCourseId());
            Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);
            jwSemesterCourse.setCckc(jwSemesterCourse.getZkc().intValue()-aLong.intValue());
            jwSemesterCourseMapper.updateById(jwSemesterCourse);
            if (jwSemesterCourse.getCckc()!=0){
                pkwc=1;
            }
        }

        if (pkwc==0){
            jwSemester1.setPkwc(0);
            jwSemesterMapper.updateById(jwSemester1);
        }

        //写入学生信息
        if (jwSemester1.getType()==2){
            QueryWrapper<JwSemesterCourseUser> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",jwSemester1.getSemesterId());
            List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(queryWrapper1);
            for (int i = 0; i < jwSemesterCourseUsers.size(); i++) {
                JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUsers.get(i);
                jwSemesterCourseUser.setId(null);
                jwSemesterCourseUser.setSemesterId(jwSemester1.getId());
                jwSemesterCourseUserMapper.insert(jwSemesterCourseUser);
            }
        }else if (jwSemester1.getType()==3){
//            JwSemesterCourseBk jwSemesterCourseBk=new JwSemesterCourseBk();
//            jwSemesterCourseBk.setSemesterId(jwSemester1.getSemesterId());
//            List<CxbkkcDto> cxbkxy = jwSemesterCourseBkMapper.cxbkxy(jwSemesterCourseBk);
            List<JwSemesterCourseBkStudent> jwSemesterCourseBkStudents = jwSemesterCourseBkStudentMapper.bySemesterId(jwSemester1.getSemesterId());
            for (int i = 0; i < jwSemesterCourseBkStudents.size(); i++) {
                JwSemesterCourseBkStudent jwSemesterCourseBkStudent = jwSemesterCourseBkStudents.get(i);
                JwSemesterCourseUser jwSemesterCourseUser =new JwSemesterCourseUser();
                jwSemesterCourseUser.setSemesterId(jwSemesterCourseBkStudent.getSemesterId());
                jwSemesterCourseUser.setOrganizationId(jwSemesterCourseBkStudent.getOrganizationId());
                jwSemesterCourseUser.setCourseId(jwSemesterCourseBkStudent.getCourseId());
                jwSemesterCourseUser.setStudentId(jwSemesterCourseBkStudent.getStudentId());
                jwSemesterCourseUser.setState(1);
                jwSemesterCourseUserMapper.insert(jwSemesterCourseUser);
            }
        }


    }

    @Override
    public void qxpk(JwSemester jwSemester) {
        JwSemester jwSemester1 = jwSemesterMapper.selectById(jwSemester.getId());
        if (jwSemester1.getType()!=1){
            throw new MyException("该学期不允许取消");
        }

        jwSemester1.setSkksrq(null);
        jwSemester1.setSkjsrq(null);
        jwSemester1.setJjrsz(null);
        jwSemester1.setKbzt(0);
        jwSemester1.setPkwc(0);
        jwSemester1.setState(1);
        jwSemesterMapper.updateById(jwSemester1);

        jwSemesterFestivalMapper.scBySemesterId(jwSemester.getId());
        jwSemesterCourseMapper.scBySemesterId(jwSemester.getId());
        jwSemesterCourseUserMapper.scBySemesterId(jwSemester.getId());
        jwSemesterCourseTimetableMapper.scBySemesterId(jwSemester.getId());

    }

    @Override
    public void sypk(JwSemester jwSemester) {
        Long semesterId = jwSemester.getSemesterId();
        JwSemester jwSemester1 = jwSemesterMapper.selectById(semesterId);
        if(jwSemester1==null){
            throw new MyException("参数错误");
        }
        if (jwSemester1.getPkwc()==0){
            throw new MyException("操作失败:不能重复集中排课");
        }


        Date skksrq = jwSemester.getSkksrq();
        Date skjsrq = jwSemester.getSkjsrq();
        jwSemester.setId(semesterId);

        QueryWrapper<JwSemesterCourse> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",semesterId);
        queryWrapper.gt("cckc",0);
        List<JwSemesterCourse> list = jwSemesterCourseMapper.selectList(queryWrapper);
        if (list.size()==0){
            throw new MyException("该学期不需要顺延课程");
        }
        if (skksrq.compareTo(jwSemester1.getSkjsrq())<1){
            throw new MyException("开始时间必须大于之前的结束时间："+DateTimeUtil.getStrDateTime3(jwSemester1.getSkjsrq()));
        }
//        jwSemester1.setSkksrq(skksrq);
        jwSemester1.setSkjsrq(skjsrq);
        jwSemester1.setPkwc(0);
        jwSemesterMapper.updateById(jwSemester1);

        List<JwFestival> festivals = jwSemesterFestivalMapper.bySemesterId(semesterId);


        while (true){
            Integer tg=0;
            for (int i = 0; i < festivals.size(); i++) {
                JwFestival festival = festivals.get(i);
                if (DateTimeUtil.getStrDateTime3(festival.getRq()).equals(DateTimeUtil.getStrDateTime3(skksrq))){
                    tg=1;
                    break;
                }
            }

            Integer zhouji = DateTimeUtil.zhouji(skksrq);
            if (zhouji==0){
                zhouji=7;
            }
            QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",jwSemester.getId());
            queryWrapper1.eq("sksj_number",zhouji);
            List<JwSemesterClassroomCourse> jwSemesterClassroomCourses1 = jwSemesterClassroomCourseMapper.selectList(queryWrapper1);
            for (int i = 0; i < jwSemesterClassroomCourses1.size(); i++) {
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourses1.get(i);

                tg=0;
//                if (jwSemesterClassroomCourse.getCourseId()!=null){
//                    for (int j = 0; j < list.size(); j++) {
//                        if (list.get(j).getCourseId().compareTo(jwSemesterClassroomCourse.getCourseId())==0){
//                            tg=1;
//                        }
//                    }
//                }

                JwSemesterCourseTimetable jwSemesterCourseTimetable=new JwSemesterCourseTimetable();
                jwSemesterCourseTimetable.setSemesterId(jwSemesterClassroomCourse.getSemesterId());
                jwSemesterCourseTimetable.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
                jwSemesterCourseTimetable.setClassroomId(jwSemesterClassroomCourse.getClassroomId());
                jwSemesterCourseTimetable.setWeeklyDayId(jwSemesterClassroomCourse.getWeeklyDayId());
                jwSemesterCourseTimetable.setSksjNumber(jwSemesterClassroomCourse.getSksjNumber());
                jwSemesterCourseTimetable.setSkkssj(jwSemesterClassroomCourse.getSkkssj());
                jwSemesterCourseTimetable.setSkjssj(jwSemesterClassroomCourse.getSkjssj());
                jwSemesterCourseTimetable.setSksc(jwSemesterClassroomCourse.getSksc());
                jwSemesterCourseTimetable.setJgxxsj(jwSemesterClassroomCourse.getJgxxsj());
                jwSemesterCourseTimetable.setRq(skksrq);
                jwSemesterCourseTimetable.setYear(DateTimeUtil.getYear(skksrq));
                jwSemesterCourseTimetable.setMonth(DateTimeUtil.getMonth(skksrq));
                jwSemesterCourseTimetable.setDay(DateTimeUtil.getDay(skksrq));
                if (tg==0 || jwSemester1.getJjrsz()==1){
                    jwSemesterCourseTimetable.setCourseId(jwSemesterClassroomCourse.getCourseId());
                    jwSemesterCourseTimetable.setTeacherId(jwSemesterClassroomCourse.getTeacherId());
                    //查询之前的数量
                    QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
                    jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
                    jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
                    jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
                    Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);

                    //查询课程的总数量
                    JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());
                    if (course!=null && aLong.intValue()>course.getKccs()){
                        continue;
                    }
                    jwSemesterCourseTimetable.setDqkc(aLong.intValue()+1);


                }else {
                    jwSemesterCourseTimetable.setDqkc(1);
                }

                jwSemesterCourseTimetableMapper.insert(jwSemesterCourseTimetable);
            }
            skksrq = DateTimeUtil.getDateAfter(skksrq, 1);
            if (skksrq.compareTo(skjsrq)==1){
                break;
            }

        }

        QueryWrapper<JwSemesterCourse> jwSemesterCourseQueryWrapper=new QueryWrapper<>();
        jwSemesterCourseQueryWrapper.eq("semester_id",semesterId);
        List<JwSemesterCourse> jwSemesterCourses = jwSemesterCourseMapper.selectList(jwSemesterCourseQueryWrapper);

        for (int i = 0; i < jwSemesterCourses.size(); i++) {
            JwSemesterCourse jwSemesterCourse = jwSemesterCourses.get(i);
            //查询之前的数量
            QueryWrapper<JwSemesterCourseTimetable> jwSemesterCourseTimetableQueryWrapper=new QueryWrapper<>();
            jwSemesterCourseTimetableQueryWrapper.eq("semester_id",jwSemesterCourse.getSemesterId());
            jwSemesterCourseTimetableQueryWrapper.eq("organization_id",jwSemesterCourse.getOrganizationId());
            jwSemesterCourseTimetableQueryWrapper.eq("course_id",jwSemesterCourse.getCourseId());
            Long aLong = jwSemesterCourseTimetableMapper.selectCount(jwSemesterCourseTimetableQueryWrapper);
            jwSemesterCourse.setCckc(jwSemesterCourse.getZkc().intValue()-aLong.intValue());
            jwSemesterCourseMapper.updateById(jwSemesterCourse);
        }
    }

}
