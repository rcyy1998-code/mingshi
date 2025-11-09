package com.yq.ms.controller.student;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.service.student.StudentService;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 学生表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@RestController
@RequestMapping("/student")
public class StudentController {

    @Resource
    StudentService studentService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        vo.setId(UserThreadLocal.get().getId());
        IPage<Student> page = studentService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("cxjz")
    public ApiResult cxjz(@RequestBody User user){
        List<User> cxjz = studentService.cxjz(user.getPhone());
        return  ApiResult.ok().data(cxjz);
    }
    @PostMapping("add")
    public ApiResult add(@RequestBody Student student){
        student.setUserId(UserThreadLocal.get().getId());
        studentService.add(student);
        return  ApiResult.ok();
    }
    @PostMapping("update")
    public ApiResult update(@RequestBody Student student){
        studentService.update(student);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody Student student){
        studentService.delete(student);
        return  ApiResult.ok();
    }
    @PostMapping("get")
    public ApiResult get(@RequestBody PageVo vo){
        Student student = studentService.get(vo.getId());
        return  ApiResult.ok().data(student);
    }
}

