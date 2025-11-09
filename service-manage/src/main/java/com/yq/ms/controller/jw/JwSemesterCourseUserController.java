package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.dto.KcbmxxDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.model.AttendanceExcel;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.service.jw.JwSemesterCourseUserService;
import com.yq.ms.utils.ExcelUtil;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import com.yq.ms.vo.OrderVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程-学员 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@RestController
@RequestMapping("/jw-semester-course-user")
public class JwSemesterCourseUserController {

    @Resource
    JwSemesterCourseUserService jwSemesterCourseUserService;

    @PostMapping("kcbmxx")
    public ApiResult page(@RequestBody JwSemesterCourseUserVo pageVo){
        IPage<KcbmxxDto> page = jwSemesterCourseUserService.kcbmxx(pageVo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("kcbmxx/daochu")
    public ApiResult pageDaochu(@RequestBody JwSemesterCourseUserVo pageVo){
        pageVo.setSize(1000);
        IPage<KcbmxxDto> page = jwSemesterCourseUserService.kcbmxx(pageVo);
        ExcelUtil.doWrite("培训学员","",KcbmxxDto.class,page.getRecords());
        return  ApiResult.ok().data(page);
    }


    @PostMapping("kcb")
    public ApiResult kcb(@RequestBody JwSemesterCourseUserVo pageVo){
        List<JwSemesterCourseUserDto> kcb = jwSemesterCourseUserService.kcb(pageVo);
        return  ApiResult.ok().data(kcb);
    }

    @PostMapping("qrxxsf")
    public ApiResult qrxxsf(@RequestBody Order order){
        jwSemesterCourseUserService.qrxxsf(order);
        return  ApiResult.ok();
    }

    @PostMapping("bmxq")
    public ApiResult bmxq(@RequestBody JwSemesterCourseUser jwSemesterCourseUser){
        KcbmxxDto bmxq = jwSemesterCourseUserService.bmxq(jwSemesterCourseUser.getId());
        return  ApiResult.ok().data(bmxq);
    }
    @PostMapping("bmkc")
    public ApiResult bmkc(@RequestBody OrderVo vo){
        Map<String, Object> bmkc = jwSemesterCourseUserService.bmkc(vo);
        return  ApiResult.ok().data(bmkc);
    }


}

