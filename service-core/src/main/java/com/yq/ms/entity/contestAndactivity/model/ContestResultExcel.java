package com.yq.ms.entity.contestAndactivity.model;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class ContestResultExcel {
    @ExcelProperty(value = "报名学员姓名",index = 0)
    private String stuName;
    /**
     * 电话
     */
    @ExcelProperty(value = "联系电话",index = 1)
    private String phone;
    @ExcelProperty(value = "所属组别",index = 2)
    private String registrationGroupName;
    @ExcelProperty(value = "类别",index = 3)
    private String registrationGroupTypeName;
    @ExcelProperty(value = "参赛类型",index = 4)
    private String entryType;
    @ExcelProperty(value = "比赛结果",index = 5)
    private String state;
    @ExcelProperty(value = "评委分数",index = 6)
    private String totalScore;
    @ExcelProperty(value = "是否批量创建",index = 7)
    private String isBatch;
    @ExcelProperty(value = "签到时间",index = 8)
    private String attendanceTime;






}
