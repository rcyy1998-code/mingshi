package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JskcDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.mapper.jw.JwSemesterMapper;
import com.yq.ms.service.jw.JwSemesterClassroomCourseService;
import com.yq.ms.utils.DcExcelUtil;
import com.yq.ms.vo.JwSemesterClassroomCourseVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <p>
 * 教务-学期信息-教室-课程 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@RestController
@RequestMapping("/jw-semester-classroom-course")
public class JwSemesterClassroomCourseController {

    @Resource
    JwSemesterClassroomCourseService jwSemesterClassroomCourseService;
    @Resource
    JwSemesterMapper jwSemesterMapper;
    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemesterClassroomCourse jwSemesterClassroomCourse){
        jwSemesterClassroomCourseService.add(jwSemesterClassroomCourse);
        return  ApiResult.ok();
    }

    @PostMapping("addAll")
    public ApiResult addAll(@RequestBody JwSemesterClassroomCourseVo vo){
        jwSemesterClassroomCourseService.addAll(vo);
        return  ApiResult.ok();
    }
    @PostMapping("xgsj")
    public ApiResult xgsj(@RequestBody JwSemesterClassroomCourse jwSemesterClassroomCourse){
        jwSemesterClassroomCourseService.xgsj(jwSemesterClassroomCourse);
        return  ApiResult.ok();
    }
    @PostMapping("update")
    public ApiResult update(@RequestBody JwSemesterClassroomCourse jwSemesterClassroomCourse){
        jwSemesterClassroomCourseService.update(jwSemesterClassroomCourse);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSemesterClassroomCourse jwSemesterClassroomCourse){
        jwSemesterClassroomCourseService.delete(jwSemesterClassroomCourse);
        return  ApiResult.ok();
    }

    @PostMapping("all")
    public ApiResult all(@RequestBody JwSemesterClassroomCourse jwSemesterClassroomCourse){
        List<List<JwSemesterClassroomCourse>> all = jwSemesterClassroomCourseService.all(jwSemesterClassroomCourse);
        return  ApiResult.ok().data(all);
    }

    @PostMapping("allDaochu")
    public ApiResult allDaochu(@RequestBody JwSemesterClassroomCourse jwSemesterClassroomCourse, HttpServletResponse response){
        List<List<JwSemesterClassroomCourse>> all = jwSemesterClassroomCourseService.all(jwSemesterClassroomCourse);

        JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterClassroomCourse.getSemesterId());
        try {
            FileOutputStream fout = new FileOutputStream("./"+jwSemester.getName()+".xls");
            new DcExcelUtil().getValue1(fout,all,jwSemesterClassroomCourse.getDcnr());
            fout.close();
            System.out.println("导出成功");
            // 读取文件
            File file = new File("./"+jwSemester.getName()+".xls"); // 文件路径
            FileInputStream fis = new FileInputStream(file);
            // 将文件流返回给前端
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");

            OutputStream outputStreams = response.getOutputStream();
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                outputStreams.write(buffer, 0, len);
            }
            outputStreams .flush();

            fis.close();
            outputStreams.close();
        } catch (Exception e){
            e.printStackTrace();
            throw new MyException("导出失败");
        }
        return  ApiResult.ok().data(all);
    }

    @PostMapping("jskc")
    public ApiResult jskc(@RequestBody JwSemesterClassroomCourseVo vo){
        IPage<JskcDto>  jskc = jwSemesterClassroomCourseService.jskc(vo);
        return  ApiResult.ok().data(jskc);
    }
    @PostMapping("xgskc")
    public ApiResult xgskc(@RequestBody JwSemesterClassroomCourseVo vo){
        IPage<JskcDto>  jskc = jwSemesterClassroomCourseService.xgskc(vo);
        return  ApiResult.ok().data(jskc);
    }
}

