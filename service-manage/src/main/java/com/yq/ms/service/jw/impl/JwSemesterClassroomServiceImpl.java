package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.*;
import com.yq.ms.mapper.jw.JwClassroomMapper;
import com.yq.ms.mapper.jw.JwClassroomWeeklyDayMapper;
import com.yq.ms.mapper.jw.JwSemesterClassroomCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterClassroomMapper;
import com.yq.ms.service.jw.JwSemesterClassroomService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期信息-关联教室 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Service
@Transactional
public class JwSemesterClassroomServiceImpl extends ServiceImpl<JwSemesterClassroomMapper, JwSemesterClassroom> implements JwSemesterClassroomService {
    @Resource
    JwSemesterClassroomMapper jwSemesterClassroomMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    JwClassroomWeeklyDayMapper jwClassroomWeeklyDayMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Override
    public void add(JwSemester jwSemester) {
        for (int j = 0; j < jwSemester.getList().size(); j++) {
            JwSemesterOrganization jwSemesterOrganization = jwSemester.getList().get(j);

            QueryWrapper<JwSemesterClassroom> queryWrapper2=new QueryWrapper<>();
            queryWrapper2.eq("semester_id",jwSemester.getSemesterId());
            queryWrapper2.eq("organization_id",jwSemesterOrganization.getOrganizationId());
            List<JwSemesterClassroom> jwSemesterClassrooms = jwSemesterClassroomMapper.selectList(queryWrapper2);
            for (int i = 0; i < jwSemesterClassrooms.size(); i++) {
                jwSemesterClassroomMapper.deleteById(jwSemesterClassrooms.get(i).getId());
            }

            for (int i = 0; i < jwSemesterOrganization.getList().size(); i++) {
                JwSemesterClassroom jwSemesterClassroom = jwSemesterOrganization.getList().get(i);

                QueryWrapper<JwSemesterClassroom> queryWrapper=new QueryWrapper<>();
                queryWrapper.eq("semester_id",jwSemester.getSemesterId());
                queryWrapper.eq("organization_id",jwSemesterOrganization.getOrganizationId());
                queryWrapper.eq("classroom_id",jwSemesterClassroom.getClassroomId());
                boolean exists = jwSemesterClassroomMapper.exists(queryWrapper);
                if (exists){
                    continue;
                }

                QueryWrapper<JwClassroomWeeklyDay> queryWrapper1=new QueryWrapper<>();
                queryWrapper1.eq("classroom_id",jwSemesterClassroom.getClassroomId());
                queryWrapper1.isNull("sksjd");
                boolean exists1 = jwClassroomWeeklyDayMapper.exists(queryWrapper1);
                if (exists1){
                    JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassroom.getClassroomId());
                    throw new MyException(jwClassroom.getName()+"时间段信息未完善,不能添加");
                }
                jwSemesterClassroom.setSemesterId(jwSemester.getSemesterId());
                jwSemesterClassroom.setOrganizationId(jwSemesterOrganization.getOrganizationId());
                jwSemesterClassroom.setState(0);
                jwSemesterClassroomMapper.insert(jwSemesterClassroom);

                for (int m = 0; m < jwSemesterClassrooms.size(); m++) {
                    if (jwSemesterClassrooms.get(m).getId().compareTo(jwSemesterClassroom.getClassroomId())==0){
                        jwSemesterClassrooms.remove(m);
                        break;
                    }
                }
            }
            for (int i = 0; i < jwSemesterClassrooms.size(); i++) {
                QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
                queryWrapper1.eq("semester_id",jwSemester.getSemesterId());
                queryWrapper1.eq("organization_id",jwSemesterOrganization.getOrganizationId());
                queryWrapper1.eq("classroom_id",jwSemesterClassrooms.get(i).getId());
                jwSemesterClassroomCourseMapper.delete(queryWrapper1);
            }
        }


    }

    @Override
    public void delete(JwSemesterClassroom jwSemesterClassroom) {
        JwSemesterClassroom jwSemesterClassroom1 = jwSemesterClassroomMapper.selectById(jwSemesterClassroom.getId());
        jwSemesterClassroomMapper.deleteById(jwSemesterClassroom.getId());

        QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("semester_id",jwSemesterClassroom1.getSemesterId());
        queryWrapper1.eq("organization_id",jwSemesterClassroom1.getOrganizationId());
        queryWrapper1.eq("classroom_id",jwSemesterClassroom1.getClassroomId());
        jwSemesterClassroomCourseMapper.delete(queryWrapper1);
    }

    @Override
    public void updateState(JwSemesterClassroom jwSemesterClassroom) {
        QueryWrapper<JwSemesterClassroom> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterClassroom.getSemesterId());
        queryWrapper.eq("organization_id",jwSemesterClassroom.getOrganizationId());
        queryWrapper.eq("classroom_id",jwSemesterClassroom.getClassroomId());
        JwSemesterClassroom jwSemesterClassroom1 = jwSemesterClassroomMapper.selectOne(queryWrapper);
        jwSemesterClassroom1.setState(1);
        jwSemesterClassroomMapper.updateById(jwSemesterClassroom1);
    }
}
