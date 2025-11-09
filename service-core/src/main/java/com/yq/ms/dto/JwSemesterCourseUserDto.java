package com.yq.ms.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.jw.JwCourse;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class JwSemesterCourseUserDto {
    private Long id;
    private Long orderId;//课程id
    private Long jcuId;
    private Long courseId;//课程id
    private Long semesterId;//课程id
    private String semesterName;//课程id
    private String kcmc;//课程名称
    private Integer state;//课程状态
    private String xymc;//学员名称
    private Long studentId;//学员id

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;//日期
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private String skkssj;//上课开始时间
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private String skjssj;//上课结束时间
    private String kcdz;//课程地址
    private String szjs;//所在教室
    private Integer dqkc;//当前课次
    private Integer zkc;//总课次
    private BigDecimal fy;//费用
    private Long qdid;//签到id
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date qdsj;//签到时间
    private Long qjid;//请假id
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date qjsj;//请假时间
    private String qjly;//请假理由

    /**
     * 退款状态: null-未申请退款  0-审核中  1-审核通过  2- 审核不通过
     * */
    private Integer auditState;
    private Integer zfzt;//支付状态：0-未支付  1-正常  2-待退款  3-已退款
    private Integer kczt;//开课状态：0-排课中 1-报名中 2-上课中 3-结束

    private JwCourse jwCourse;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date skksrq;

    private Long jsccId;
}
