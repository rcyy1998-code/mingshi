package com.yq.ms.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class JwCourseDto {
    private Long id;
    private Long courseId;
    /**
     * 名称
     */
    private String name;

    /**
     * 费用
     */
    private BigDecimal fy;

    /**
     * 课程次数
     */
    private Integer kccs;

    /**
     * 上课时长
     */
    private Integer dksc;
    /**
     * 最小年龄
     */
    private Integer zxnl;

    /**
     * 最大年龄
     */
    private Integer zdnl;

    /**
     * 预计招生
     */
    private Integer yjzs;

    /**
     * 咨询电话
     */
    private String zxdh;

    /**
     * 展示图片
     */
    private String img;

    private Integer bmrs;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bmjsrq;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bmksrq;

    private String dlName ;// 班型
    private String zyName ;// 班型
    private String bxName ;// 班型
}
