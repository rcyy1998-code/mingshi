package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwSemesterCourseUserVo extends PageVo {
    private Long studentId;
    private Integer zfzt;//支付状态：0-未支付  1-正常  2-待退款  3-已退款
    private Integer kczt;//开课状态：0-排课中 1-报名中 2-上课中 3-结束
    private String ksrq;//开始日期
    private String jsrq;//结束日期
    private Long userId;
    private String dqrq;
    private String dlName;
    private Long courseId;
    private Long organizationId;
    private Long semesterId;
    private Long jcuId;
    private String studentName;
    private String phone;
    private Integer payType;
}
