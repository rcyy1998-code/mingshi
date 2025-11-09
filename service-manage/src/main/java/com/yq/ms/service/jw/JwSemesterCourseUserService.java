package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.dto.KcbmxxDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.KQTeacherToStudent;
import com.yq.ms.entity.contestAndactivity.model.Kqtj;
import com.yq.ms.entity.jw.JwClassroom;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.order.Order;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import com.yq.ms.vo.OrderDetailsVo;
import com.yq.ms.vo.OrderVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-教室管理 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwSemesterCourseUserService extends IService<JwSemesterCourseUser> {


    List<JwSpeciality> courseDL(Long id);

    List<JwSpeciality> courseZY(EventDynamicsModel eventDynamicsModel);

    List<JwCourse> courseKC(EventDynamicsModel eventDynamicsModel);

    Page<JwSemesterCourseUser> courseUser(EventDynamicsModel eventDynamicsModel);


    List<JwSpeciality> kqdl(EventDynamicsModel eventDynamicsModel);

    List<JwSpeciality> kqzy(EventDynamicsModel eventDynamicsModel);

    List<JwSpeciality> kqkc(EventDynamicsModel eventDynamicsModel);

    Page<KQTeacherToStudent> kqjs(EventDynamicsModel eventDynamicsModel);

    Page<KQTeacherToStudent> kqxy(EventDynamicsModel eventDynamicsModel);

    Page<KQTeacherToStudent> qqjs(EventDynamicsModel eventDynamicsModel);

    Page<KQTeacherToStudent> qqxy(EventDynamicsModel eventDynamicsModel);

    Kqtj kqOrqq(EventDynamicsModel eventDynamicsModel);
    List<JwSemesterCourseUserDto> kcb(@Param("v") JwSemesterCourseUserVo vo);

    IPage<KcbmxxDto> kcbmxx(JwSemesterCourseUserVo vo);

    void qrxxsf(Order order);

    KcbmxxDto bmxq(Long id);


    Map<String,Object> bmkc(OrderVo vo);

    Kqtj cwtj(PageVo vo);

    Kqtj cptj(PageVo vo);
}
