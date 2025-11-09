package com.yq.ms.entity.contestAndactivity.model;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>
 * 签到表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
public class FractionExcel {
    /**
     * 赛事名
     */
    @ExcelProperty(value = "赛事名称",index = 0)
    private String contestName;

    @ExcelProperty(value = "报名学员姓名",index = 1)
    private String username;
    @ExcelProperty(value = "联系电话",index = 2)
    private String phone;

    /**
     * 签到号码
     */
    @ExcelProperty(value = "签到编码",index = 3)
    private String attendanceNumber;


    @ExcelProperty(value = "打分方式",index = 4)
    private String judgeTypeName;
    /**
     * 签到时间
     */
    @ExcelProperty(value = "分组名称",index = 5)
    private String roomName;


    /**
     *
     */
    @ExcelProperty(value = "总分",index = 6)
    private BigDecimal totalScore;

}
