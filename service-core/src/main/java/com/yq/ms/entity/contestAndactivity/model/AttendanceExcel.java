package com.yq.ms.entity.contestAndactivity.model;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 签到表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
public class AttendanceExcel  {
    @ExcelProperty(value = "报名学员姓名",index = 2)
    private String stuName;
    @ExcelProperty(value = "联系电话",index = 3)
    private String phone;
    /**
     * 签到时间
     */
    @ExcelProperty(value = "签到时间",index = 5)
    private String attendanceTime;
    /**
     * 签到号码
     */
    @ExcelProperty(value = "签到编码",index = 6)
    private String attendanceNumber;

    /**
     * 签到方式  0-学生签到 1-教师代签
     */
    @ExcelProperty(value = "签到方式",index = 4)
    private String attendanceType;

    /**
     * 赛事名
     */
    @ExcelProperty(value = "赛事名称",index = 0)
    private String contestName;


    /**
     * 用户名
     */
    @ExcelProperty(value = "报名用户",index = 1)
    private String wechatName;

}
