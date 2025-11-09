package com.yq.ms.entity.contestAndactivity.model;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * <p>
 * 签到表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
public class ClaimRecordExcel {
    @ExcelProperty(value = "报名学员姓名",index = 1)
    private String stuName;
    @ExcelProperty(value = "赛事名称",index = 0)
    private String contestName;
    @ExcelProperty(value = "联系电话",index = 2)
    private String phone;
    @ExcelProperty(value = "地址",index = 5)
    private String sceneAddress;
    @ExcelProperty(value = "签到号码",index = 3)
    private String attendanceNum;
    @ExcelProperty(value = "领取方式",index = 4)
    private String isSceneEmail;



}
