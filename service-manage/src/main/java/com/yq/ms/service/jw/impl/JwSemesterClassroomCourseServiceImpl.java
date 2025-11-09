package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.dto.JskcDto;
import com.yq.ms.entity.jw.*;
import com.yq.ms.mapper.jw.JwClassroomWeeklyDayTimeMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterClassroomCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterClassroomMapper;
import com.yq.ms.service.jw.JwSemesterClassroomCourseService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwSemesterClassroomCourseVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 * 教务-学期信息-教室-课程 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Service
@Transactional
public class JwSemesterClassroomCourseServiceImpl extends ServiceImpl<JwSemesterClassroomCourseMapper, JwSemesterClassroomCourse> implements JwSemesterClassroomCourseService {

    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    JwCourseMapper jwCourseMapper;

    @Override
    public void add(JwSemesterClassroomCourse jwSemesterClassroomCourse) {
        Date skkssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+jwSemesterClassroomCourse.getSkkssjStr()+":00");
        Date date = DateTimeUtil.laterDateTime(jwSemesterClassroomCourse.getSksc()+jwSemesterClassroomCourse.getJgxxsj(), skkssj);
        jwSemesterClassroomCourse.setSkjssj(date);
        jwSemesterClassroomCourse.setSkjssjStr(DateTimeUtil.getStrDateTime5(date));
        Long cxsfch = jwSemesterClassroomCourseMapper.cxsfch(jwSemesterClassroomCourse);
        if (cxsfch!=null && cxsfch>0){
            throw new MyException("时间冲突");
        }
        date = DateTimeUtil.laterDateTime(jwSemesterClassroomCourse.getSksc(), skkssj);
        jwSemesterClassroomCourse.setSkkssj(skkssj);
        jwSemesterClassroomCourse.setSkjssj(date);
        jwSemesterClassroomCourseMapper.insert(jwSemesterClassroomCourse);
    }

    @Override
    public void xgsj(JwSemesterClassroomCourse jwSemesterClassroomCourse) {

        JwSemesterClassroomCourse course = jwSemesterClassroomCourseMapper.selectById(jwSemesterClassroomCourse.getId());

        Date skkssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+jwSemesterClassroomCourse.getSkkssjStr()+":00");
        Date date = DateTimeUtil.laterDateTime(jwSemesterClassroomCourse.getSksc()+jwSemesterClassroomCourse.getJgxxsj(), skkssj);
        jwSemesterClassroomCourse.setSkjssj(date);
        jwSemesterClassroomCourse.setSkjssjStr(DateTimeUtil.getStrDateTime5(date));
        Long cxsfch = jwSemesterClassroomCourseMapper.cxsfch(jwSemesterClassroomCourse);
        if (cxsfch!=null && cxsfch>0){
            throw new MyException("时间冲突");
        }
        date = DateTimeUtil.laterDateTime(jwSemesterClassroomCourse.getSksc(), skkssj);
        course.setSkkssj(skkssj);
        course.setSkjssj(date);
        course.setSksc(jwSemesterClassroomCourse.getSksc());
        jwSemesterClassroomCourseMapper.updateById(course);
    }

    @Override
    public void qk(JwSemesterClassroomCourse jwSemesterClassroomCourse) {
        jwSemesterClassroomCourseMapper.qk(jwSemesterClassroomCourse.getId());
    }

    @Override
    public void update(JwSemesterClassroomCourse jwSemesterClassroomCourse) {
        JwSemesterClassroomCourse cou = jwSemesterClassroomCourseMapper.selectById(jwSemesterClassroomCourse.getId());
        if (jwSemesterClassroomCourse.getCourseId()!=null){

            JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());
            Integer dksc = course.getDksc();
            Integer sksc = cou.getSksc();
            if (dksc>sksc){
                QueryWrapper<JwSemesterClassroomCourse> queryWrapper=new QueryWrapper<>();
                queryWrapper.eq("semester_id",cou.getSemesterId());
                queryWrapper.eq("organization_id",cou.getOrganizationId());
                queryWrapper.eq("classroom_id",cou.getClassroomId());
                queryWrapper.eq("sksj_number",cou.getSksjNumber());
                queryWrapper.gt("skkssj",cou.getSkkssj());
                queryWrapper.isNotNull("course_id");
                boolean exists = jwSemesterClassroomCourseMapper.exists(queryWrapper);
                if (exists){
                    throw new MyException("排课失败");
                }
                queryWrapper=new QueryWrapper<>();
                queryWrapper.eq("semester_id",cou.getSemesterId());
                queryWrapper.eq("organization_id",cou.getOrganizationId());
                queryWrapper.eq("classroom_id",cou.getClassroomId());
                queryWrapper.eq("sksj_number",cou.getSksjNumber());
                queryWrapper.gt("skkssj",cou.getSkkssj());
                List<JwSemesterClassroomCourse> jwSemesterClassroomCourses = jwSemesterClassroomCourseMapper.selectList(queryWrapper);
                for (int i = 0; i < jwSemesterClassroomCourses.size(); i++) {
                    JwSemesterClassroomCourse semesterClassroomCourse = jwSemesterClassroomCourses.get(i);
                    Date date = DateTimeUtil.laterDateTime((dksc - sksc)*(i+1), DateTimeUtil.toSimpleDateTime("2024-01-01 " + DateTimeUtil.getStrDateTime5(semesterClassroomCourse.getSkkssj()) + ":00"));
                    Date date1 = DateTimeUtil.laterDateTime(dksc , date);
                    semesterClassroomCourse.setSkkssj(DateTimeUtil.toSimpleDateTime1(DateTimeUtil.getStrDateTime5(date)));
                    semesterClassroomCourse.setSkjssj(DateTimeUtil.toSimpleDateTime1(DateTimeUtil.getStrDateTime5(date1)));
                    semesterClassroomCourse.setSksc(dksc);
                    jwSemesterClassroomCourseMapper.updateById(semesterClassroomCourse);
                }
            }
            cou.setCourseId(jwSemesterClassroomCourse.getCourseId());
            cou.setTeacherId(jwSemesterClassroomCourse.getTeacherId());
//            Date date = DateTimeUtil.laterDateTime(dksc - sksc, DateTimeUtil.toSimpleDateTime("2024-01-01 " + DateTimeUtil.getStrDateTime5(cou.getSkkssj()) + ":00"));
            Date date1 = DateTimeUtil.laterDateTime(dksc - sksc, DateTimeUtil.toSimpleDateTime("2024-01-01 " + DateTimeUtil.getStrDateTime5(cou.getSkjssj()) + ":00"));
//            cou.setSkkssj(DateTimeUtil.toSimpleDateTime1(DateTimeUtil.getStrDateTime5(date)));
            cou.setSkjssj(DateTimeUtil.toSimpleDateTime1(DateTimeUtil.getStrDateTime5(date1)));
            cou.setSksc(dksc);
            jwSemesterClassroomCourseMapper.updateById(cou);

        }else{
            jwSemesterClassroomCourseMapper.qk(jwSemesterClassroomCourse.getId());
        }

    }

    @Override
    public void delete(JwSemesterClassroomCourse jwSemesterClassroomCourse) {
        jwSemesterClassroomCourseMapper.deleteById(jwSemesterClassroomCourse.getId());
    }

    @Override
    public List<List<JwSemesterClassroomCourse>> all(JwSemesterClassroomCourse jwSemesterClassroomCourse) {

        List<List<JwSemesterClassroomCourse>> list=new ArrayList<>();
        for (int i = 1; i <8 ; i++) {
            jwSemesterClassroomCourse.setSksjNumber(i);
            List<JwSemesterClassroomCourse> all = jwSemesterClassroomCourseMapper.all(jwSemesterClassroomCourse);
//            if (all.size()==0){
//                for (int j = 1; j < 8; j++) {
//                    QueryWrapper<JwClassroomWeeklyDayTime> queryWrapper=new QueryWrapper<>();
//                    queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
//                    queryWrapper.eq("classroom_id",jwSemesterClassroomCourse.getClassroomId());
//                    queryWrapper.eq("sksj_number",j);
//                    queryWrapper.orderByAsc("skkssj");
//                    List<JwClassroomWeeklyDayTime> jwClassroomWeeklyDayTimes = jwClassroomWeeklyDayTimeMapper.selectList(queryWrapper);
//                    for (int k = 0; k < jwClassroomWeeklyDayTimes.size(); k++) {
//                        JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime = jwClassroomWeeklyDayTimes.get(k);
//                        JwSemesterClassroomCourse course=new JwSemesterClassroomCourse();
//                        course.setSemesterId(jwSemesterClassroomCourse.getSemesterId());
//                        course.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
//                        course.setClassroomId(jwSemesterClassroomCourse.getClassroomId());
//                        course.setWeeklyDayId(jwClassroomWeeklyDayTime.getWeeklyDayId());
//                        course.setSksjNumber(jwClassroomWeeklyDayTime.getSksjNumber());
//                        course.setSkkssj(jwClassroomWeeklyDayTime.getSkkssj());
//                        course.setSkjssj(jwClassroomWeeklyDayTime.getSkjssj());
//                        course.setSksc(jwClassroomWeeklyDayTime.getSksc());
//                        course.setJgxxsj(jwClassroomWeeklyDayTime.getJgxxsj());
//                        jwSemesterClassroomCourseMapper.insert(course);
//                    }
//                }
//
//            }
//            all = jwSemesterClassroomCourseMapper.all(jwSemesterClassroomCourse);
            list.add(all);
        }

        return list;
    }



    @Override
    public void addAll(JwSemesterClassroomCourseVo vo) {
        Long sc = jwSemesterClassroomCourseMapper.sc(vo.getSemesterId(), vo.getOrganizationId(), vo.getClassroomId(), vo.getSksjNumber());


        List<String> xxsjds = vo.getXxsjds();
        Integer i=0;
        Date skkssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+vo.getSkkssj()+":00");
        Date skjssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+vo.getSkjssj()+":00");
        Integer sksc = vo.getSksc();
        Integer jgxxsj = vo.getJgxxsj();
        while (i<100){

            Date a=DateTimeUtil.laterDateTime(sksc,skkssj);
            Integer cc=0;
            for (int j = 0; j < xxsjds.size(); j++) {
                String s = xxsjds.get(j);
                String[] split = s.split("-");
                Date s1 = DateTimeUtil.toSimpleDateTime("2024-01-01 "+split[0]+":00");
                Date s2 = DateTimeUtil.toSimpleDateTime("2024-01-01 "+split[1]+":00");
                if (s1.compareTo(skkssj)==-1 && s2.compareTo(skkssj)==1){
                    cc=1;
                    skkssj=s2;
                    continue;
                }
            }
            if (cc==1){
                continue;
            }
            i++;

            JwSemesterClassroomCourse course=new JwSemesterClassroomCourse();
            course.setSemesterId(vo.getSemesterId());
            course.setOrganizationId(vo.getOrganizationId());
            course.setClassroomId(vo.getClassroomId());
            course.setSksjNumber(vo.getSksjNumber());

            course.setSkkssj(skkssj);
            course.setSkjssj(a);
            course.setSksc(vo.getSksc());
            course.setJgxxsj(jgxxsj);
            jwSemesterClassroomCourseMapper.insert(course);
            skkssj=DateTimeUtil.laterDateTime(jgxxsj,a);
            if (skkssj.compareTo(skjssj)==1 || skkssj.compareTo(skjssj)==0){
                break;
            }
        }

    }

    @Override
    public IPage<JskcDto> jskc(JwSemesterClassroomCourseVo vo) {
        IPage<JskcDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        IPage<JskcDto> jskc = jwSemesterClassroomCourseMapper.jskc(iPage, vo);
        return jskc;
    }

    @Override
    public IPage<JskcDto> xgskc(JwSemesterClassroomCourseVo vo) {
        IPage<JskcDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        IPage<JskcDto> jskc = jwSemesterClassroomCourseMapper.xgskc(iPage, vo);
        return jskc;
    }
}
