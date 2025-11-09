package com.yq.ms.controller.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.MyException;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.dto.QdxxDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.mapper.jw.JwSemesterMapper;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.service.jw.JwSemesterCourseXgsService;
import com.yq.ms.utils.DcExcelUtil;
import com.yq.ms.vo.QdxxVo;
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

import static org.apache.ibatis.ognl.DynamicSubscript.all;

/**
 * <p>
 * 教务-课程-时间表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@RestController
@RequestMapping("/jw-semester-course-timetable")
public class JwSemesterCourseTimetableController {

    @Resource
    JwSemesterCourseTimetableService jwSemesterCourseTimetableService;
    @Resource
    JwSemesterCourseXgsService jwSemesterCourseXgsService;
    @Resource
    JwSemesterMapper jwSemesterMapper;

    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        jwSemesterCourseTimetableService.add(jwSemesterCourseTimetable);
        return  ApiResult.ok();
    }
    @PostMapping("update")
    public ApiResult update(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        jwSemesterCourseTimetableService.update(jwSemesterCourseTimetable);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        jwSemesterCourseTimetableService.delete(jwSemesterCourseTimetable);
        return  ApiResult.ok();
    }
    @PostMapping("all")
    public ApiResult all(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        List<Object> all = jwSemesterCourseTimetableService.all(jwSemesterCourseTimetable);
        return  ApiResult.ok().data(all);
    }

    @PostMapping("htqdxx")
    public ApiResult htqdxx(@RequestBody QdxxVo vo){
        IPage<QdxxDto> htqdxx = jwSemesterCourseTimetableService.htqdxx(vo);

        return  ApiResult.ok().data(htqdxx);
    }
    @PostMapping("qdlb")
    public ApiResult qdlb(@RequestBody JwSemesterCourseUser jwSemesterCourseUser){
        List<QdlbDto> qdlb = jwSemesterCourseXgsService.qdlb(jwSemesterCourseUser);
        return  ApiResult.ok().data(qdlb);
    }

    @PostMapping("zkb")
    public ApiResult zkb(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        List<Map<String,Object>> zkb = jwSemesterCourseTimetableService.zkb(jwSemesterCourseTimetable);
        return  ApiResult.ok().data(zkb);
    }

    @PostMapping("zkb/dc")
    public ApiResult zkbDc(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable, HttpServletResponse response){
        JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourseTimetable.getSemesterId());
        List<Map<String,Object>> zkb = jwSemesterCourseTimetableService.zkb(jwSemesterCourseTimetable);
        try {
            FileOutputStream fout = new FileOutputStream("./"+jwSemester.getName()+".xls");
            new DcExcelUtil().getValue(fout,zkb);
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
        return  ApiResult.ok().data(zkb);
    }
    @PostMapping("kckb")
    public ApiResult kckb(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        List<Object> zkb = jwSemesterCourseTimetableService.kckb(jwSemesterCourseTimetable);
        return  ApiResult.ok().data(zkb);
    }
    @PostMapping("jskb")
    public ApiResult jskb(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        List<Object> zkb = jwSemesterCourseTimetableService.jskb(jwSemesterCourseTimetable);
        return  ApiResult.ok().data(zkb);
    }
    @PostMapping("rqkb")
    public ApiResult rqkb(@RequestBody JwSemesterCourseTimetable jwSemesterCourseTimetable){
        List<Object> zkb = jwSemesterCourseTimetableService.rqkb(jwSemesterCourseTimetable);
        return  ApiResult.ok().data(zkb);
    }
}

