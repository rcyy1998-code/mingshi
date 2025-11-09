package com.yq.ms.service.student.impl;

import com.baomidou.mybatisplus.annotation.TableField;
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
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.entity.student.StudentExtend;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.area.AreaCityMapper;
import com.yq.ms.mapper.area.AreaProvinceMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.student.StudentExtendMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.student.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.swing.plaf.synth.Region;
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
    AreaCityMapper areaCityMapper;
    @Resource
    AreaProvinceMapper areaProvinceMapper;
    @Resource
    UserMapper userMapper;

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
            studentExtend.setId(null);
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
    public IPage<Student> page(PageVo vo) {
        IPage<Student> iPage=new Page<>(vo.getPage(),vo.getSize());
        studentMapper.page(iPage,vo);
        return iPage;
    }

    @Override
    public Student get(Long id) {
        Student student = studentMapper.selectById(id);
        List<StudentExtend> all = studentExtendMapper.all(id);
        student.setList(all);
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
            student.setRegionName(qy);
        }
        QueryWrapper<StudentExtend> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("student_id",student.getId());
        queryWrapper.eq("type",2);
        List<StudentExtend> studentExtends = studentExtendMapper.selectList(queryWrapper);
        for (int i = 0; i < studentExtends.size(); i++) {
            StudentExtend studentExtend = studentExtends.get(i);
            User user = userMapper.selectById(studentExtend.getParentId());
            studentExtends.get(i).setUserName(user.getWechatName());
            studentExtends.get(i).setUserPhone(user.getPhone());
            studentExtends.get(i).setUserImg(user.getWechatHeadPortrait());
        }
        student.setList(studentExtends);
        return student;
    }

    @Override
    public List<User> cxjz(String phone) {
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("phone",phone);
        queryWrapper.eq("type",30);
        List<User> users = userMapper.selectList(queryWrapper);
        return users;
    }
}
