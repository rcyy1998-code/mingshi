package com.yq.ms.service.student.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.area.AreaCity;
import com.yq.ms.entity.area.AreaProvince;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.entity.student.StudentExtend;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.area.AreaCityMapper;
import com.yq.ms.mapper.area.AreaProvinceMapper;
import com.yq.ms.mapper.contestAndactivity.StudentRegistrationMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.student.StudentExtendMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.student.StudentService;
import com.yq.ms.vo.StudentVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 学生表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
@Transactional
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Resource
    StudentMapper studentMapper;
    @Resource
    StudentExtendMapper studentExtendMapper;
    @Resource
    AreaAreaMapper areaAreaMapper;
    @Resource
    UserMapper userMapper;
    @Resource
    AreaCityMapper areaCityMapper;
    @Resource
    AreaProvinceMapper areaProvinceMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Override
    public void add(Student student) {
        QueryWrapper<Student> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("id_card",student.getIdCard());
        queryWrapper.eq("user_id", UserThreadLocal.get().getId());
        boolean exists = studentMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("身份证号重复");
        }

        studentMapper.insert(student);

        for (int i = 0; i < student.getList().size(); i++) {
            StudentExtend studentExtend = student.getList().get(i);
            studentExtend.setStudentId(student.getId());
            studentExtend.setType(2);
            studentExtendMapper.insert(studentExtend);
        }
        StudentExtend studentExtend = new StudentExtend();
        studentExtend.setStudentId(student.getId());
        studentExtend.setParentId(student.getUserId());
        studentExtend.setType(1);
        studentExtendMapper.insert(studentExtend);
    }

    @Override
    public void delete(Student student) {
        studentMapper.deleteById(student.getId());
        QueryWrapper<StudentExtend> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("student_id",student.getId());
        studentExtendMapper.delete(queryWrapper);
    }

    @Override
    public void update(Student student) {
        QueryWrapper<Student> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("id_card",student.getIdCard());
        queryWrapper2.eq("user_id", UserThreadLocal.get().getId());
        queryWrapper2.notIn("id",student.getId());
        boolean exists = studentMapper.exists(queryWrapper2);
        if (exists){
            throw new MyException("身份证号重复");
        }

        Student s = studentMapper.selectById(student.getId());
        studentMapper.updateById(student);

        QueryWrapper<StudentExtend> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("student_id",student.getId());
        studentExtendMapper.delete(queryWrapper);
        
        for (int i = 0; i < student.getList().size(); i++) {
            StudentExtend studentExtend = student.getList().get(i);
            studentExtend.setStudentId(student.getId());
            studentExtend.setType(2);
            studentExtendMapper.insert(studentExtend);
        }
        StudentExtend studentExtend = new StudentExtend();
        studentExtend.setStudentId(student.getId());
        studentExtend.setParentId(s.getUserId());
        studentExtend.setType(1);
        studentExtendMapper.insert(studentExtend);
    }

    @Override
    public IPage<Student> page(StudentVo vo) {
        IPage<Student> iPage=new Page<>(vo.getPage(),vo.getSize());
        studentMapper.pageHt(iPage,vo);

        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Student student = iPage.getRecords().get(i);
            AreaArea areaArea = areaAreaMapper.selectById(student.getRegionId());String qy="";
            if (areaArea!=null){
                qy=areaArea.getName();
                if (areaArea!=null){
                    AreaCity areaCity = areaCityMapper.selectById(areaArea.getPid());
                    qy=areaCity.getName()+"-"+qy;
                    if (areaCity!=null){
                        AreaProvince areaProvince = areaProvinceMapper.selectById(areaCity.getPid());
                        qy=areaProvince.getName()+"-"+qy;
                    }
                }
                iPage.getRecords().get(i).setRegionName(qy);
            }
            Long kc = jwSemesterCourseUserMapper.selectCount(new QueryWrapper<JwSemesterCourseUser>()
                    .eq("student_id", iPage.getRecords().get(i).getId()).eq("state",1));
            iPage.getRecords().get(i).setKcSum(kc);
            Long hd = studentRegistrationMapper.selectCount(new QueryWrapper<StudentRegistration>()
                    .eq("stu_id", iPage.getRecords().get(i).getId())
                    .isNotNull("activity_id"));
            iPage.getRecords().get(i).setHdSum(hd);

            Long ss = studentRegistrationMapper.selectCount(new QueryWrapper<StudentRegistration>()
                    .eq("stu_id", iPage.getRecords().get(i).getId())
                    .isNotNull("contest_id"));
            iPage.getRecords().get(i).setSsSum(ss);
        }
        return iPage;
    }

    @Override
    public Student get(Long id) {
        Student student = studentMapper.selectById(id);
        List<StudentExtend> all = studentExtendMapper.all(id);
        student.setList(all);
        AreaArea areaArea = areaAreaMapper.selectById(student.getRegionId());
        if (areaArea!=null){
            student.setRegionName(areaArea.getName());
        }

        return student;
    }

    @Override
    public List<Student> byUserMobile(String mobile) {
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("phone",mobile);
        queryWrapper.eq("type",30);
        User user = userMapper.selectOne(queryWrapper);
        if (user!=null){
            List<Student> students = studentMapper.byUserId(user.getId());
            return students;
        }
        return new ArrayList<>();
    }
}
