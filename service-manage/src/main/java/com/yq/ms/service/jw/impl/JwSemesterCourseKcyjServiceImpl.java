package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.KckcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSemesterCourseKcyj;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.mapper.jw.JwSemesterClassroomCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseKcyjMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseTimetableMapper;
import com.yq.ms.service.jw.JwSemesterCourseKcyjService;
import com.yq.ms.vo.JwSemesterCourseKcyjVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-课程移交 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Service
@Transactional
public class JwSemesterCourseKcyjServiceImpl extends ServiceImpl<JwSemesterCourseKcyjMapper, JwSemesterCourseKcyj> implements JwSemesterCourseKcyjService {

    @Resource
    JwSemesterCourseKcyjMapper jwSemesterCourseKcyjMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;

    @Override
    public IPage<JwSemesterCourseKcyj> page(JwSemesterCourseKcyjVo vo) {
        if (vo.getId()!=null){
            JwSemesterClassroomCourse jwSemesterCourse = jwSemesterClassroomCourseMapper.selectById(vo.getId());
            vo.setSemesterId(jwSemesterCourse.getSemesterId());
            vo.setOrganizationId1(jwSemesterCourse.getOrganizationId());
            vo.setCourseId(jwSemesterCourse.getCourseId());
            vo.setCxjg(1);
        }

        IPage<JwSemesterCourseKcyj> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseKcyjMapper.page(iPage,vo);
        return iPage;
    }

    @Override
    public void audit(JwSemesterCourseKcyj jwSemesterCourseKcyj) {
        JwSemesterCourseKcyj jwSemesterCourseKcyj1 = jwSemesterCourseKcyjMapper.selectById(jwSemesterCourseKcyj.getId());
        if (jwSemesterCourseKcyj1==null || jwSemesterCourseKcyj1.getAuditState()!=0){
            return;
        }
        jwSemesterCourseKcyj1.setAuditState(jwSemesterCourseKcyj.getAuditState());
        jwSemesterCourseKcyj1.setAuditTime(new Date());
        jwSemesterCourseKcyj1.setAuditExplain(jwSemesterCourseKcyj.getAuditExplain());
        jwSemesterCourseKcyj1.setAuditUserId(UserThreadLocal.get().getId());

        jwSemesterCourseKcyjMapper.updateById(jwSemesterCourseKcyj1);

        if (jwSemesterCourseKcyj1.getAuditState()==1){
            JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseKcyj1.getTimetableId());
            timetable.setTeacherId(jwSemesterCourseKcyj1.getByjjsId());
            jwSemesterCourseTimetableMapper.updateById(timetable);
        }
    }

    @Override
    public void add(JwSemesterCourseKcyj jwSemesterCourseKcyj) {
        if (jwSemesterCourseKcyj.getByjjsId()==null){
            throw new MyException("byjjsId 不能为null");
        }
//        jwSemesterCourseKcyj.setYjjsId(UserThreadLocal.get().getTeacherId());
        jwSemesterCourseKcyj.setAuditState(0);
        jwSemesterCourseKcyjMapper.insert(jwSemesterCourseKcyj);
    }


    @Override
    public List<KckcDto> kckc(JwSemesterCourseKcyj jwSemesterCourseKcyj) {

//        JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseKcyj.getId());
        JwSemesterClassroomCourse jwSemesterCourse = jwSemesterClassroomCourseMapper.selectById(jwSemesterCourseKcyj.getId());
        jwSemesterCourseKcyj.setSemesterId(jwSemesterCourse.getSemesterId());
        jwSemesterCourseKcyj.setOrganizationId(jwSemesterCourse.getOrganizationId());
        jwSemesterCourseKcyj.setCourseId(jwSemesterCourse.getCourseId());

//        jwSemesterCourseKcyj.setTeacherId(UserThreadLocal.get().getTeacherId());
        jwSemesterCourseKcyj.setRq("2024-01-01");//DateTimeUtil.getStrDateTime3(new Date())
        List<KckcDto> kckc = jwSemesterCourseKcyjMapper.kckc(jwSemesterCourseKcyj);
        return kckc;
    }
}
