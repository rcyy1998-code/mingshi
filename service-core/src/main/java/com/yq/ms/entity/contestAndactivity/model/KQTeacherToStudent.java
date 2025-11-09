package com.yq.ms.entity.contestAndactivity.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class KQTeacherToStudent {
    /**
     * 大类
     */

    private String dlName;

    /**
     * 专业
     */

    private String zyName;

    /**
     * 班型
     */
    private String bxName;

    /**
     * 课程
     */
    private String kcName;
    /**
     * 学期
     */
    private String semesterName;
    /**
     * 教师或者学员姓名
     */
    private String name;
    /**
     * 上课课次
     */
    private String time;
    /**
     * 剩余课次
     */
    private String elseTime;

    /**
     * 签到方式
     */
    private String type;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

}
