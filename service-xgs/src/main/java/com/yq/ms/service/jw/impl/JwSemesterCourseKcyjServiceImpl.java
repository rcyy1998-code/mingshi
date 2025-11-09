package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.KckcDto;
import com.yq.ms.dto.WdkcDto;
import com.yq.ms.entity.jw.JwSemesterCourseKcyj;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.mapper.jw.JwSemesterCourseKcyjMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseTimetableMapper;
import com.yq.ms.service.jw.JwSemesterCourseKcyjService;
import com.yq.ms.utils.DateTimeUtil;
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
    @Override
    public void add(JwSemesterCourseKcyj jwSemesterCourseKcyj) {
        if (jwSemesterCourseKcyj.getByjjsId()==null){
            throw new MyException("byjjsId 不能为null");
        }
        jwSemesterCourseKcyj.setYjjsId(UserThreadLocal.get().getTeacherId());
        jwSemesterCourseKcyj.setAuditState(0);
        jwSemesterCourseKcyjMapper.insert(jwSemesterCourseKcyj);
    }

    @Override
    public IPage<JwSemesterCourseKcyj> page(JwSemesterCourseKcyjVo vo) {
//        vo.setYjjsId(UserThreadLocal.get().getTeacherId());
        vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        IPage<JwSemesterCourseKcyj> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseKcyjMapper.page(iPage,vo);

        return iPage;
    }

    @Override
    public List<WdkcDto> wdkc() {
        JwSemesterCourseKcyj jwSemesterCourseKcyj=new JwSemesterCourseKcyj();
        jwSemesterCourseKcyj.setTeacherId(UserThreadLocal.get().getTeacherId());
        jwSemesterCourseKcyj.setRq(DateTimeUtil.getStrDateTime3(new Date()));
        List<WdkcDto> wdkc = jwSemesterCourseKcyjMapper.wdkc(jwSemesterCourseKcyj);
        return wdkc;
    }

    @Override
    public List<KckcDto> kckc(JwSemesterCourseKcyj jwSemesterCourseKcyj) {
        JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseKcyj.getId());
        jwSemesterCourseKcyj.setSemesterId(timetable.getSemesterId());
        jwSemesterCourseKcyj.setOrganizationId(timetable.getOrganizationId());
        jwSemesterCourseKcyj.setCourseId(timetable.getCourseId());

        jwSemesterCourseKcyj.setTeacherId(UserThreadLocal.get().getTeacherId());
        jwSemesterCourseKcyj.setRq("2024-01-01");//DateTimeUtil.getStrDateTime3(new Date())
        List<KckcDto> kckc = jwSemesterCourseKcyjMapper.kckc(jwSemesterCourseKcyj);
        return kckc;
    }
}
