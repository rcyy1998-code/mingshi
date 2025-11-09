package com.yq.ms.entity.contestAndactivity.model;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import com.yq.ms.entity.contestAndactivity.ContestFormTeam;
import com.yq.ms.entity.contestAndactivity.SysDic;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 学生报名表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
public class StudentRegistrationSS {
    private static final long serialVersionUID = 1L;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话",index = 5)
    private String phone;

    /**
     * 团长/学员姓名
     */
    @ExcelProperty(value = "报名学员姓名",index =4)
    private String stuName;



    /**
     *费用
     */
    @ExcelProperty(value = "费用",index =6)
    private BigDecimal fee;


    /**
     *  0-待收费  1-已收费  2-待退费  3-已退费 4-拒绝退费  5-免费通过
     */
    @ExcelProperty(value = "订单状态",index =7)
    private Integer  feeExamine;


    /**
     * 赛事名
     */
    @TableField(exist = false)
    @ExcelProperty(value = "赛事名称",index = 2)
    private String  contestName;



    /**
     * 0-杯赛  1-联赛
     */
    @TableField(exist = false)
    @ExcelProperty(value = "赛事类型",index = 1)
    private Integer contestType;



    @TableField(exist = false)
    @ExcelProperty(value = "阵地名称",index = 0)
    private String organizationName;
    /**
     * 赛点名
     */
    @TableField(exist = false)
    @ExcelProperty(value = "赛点名",index = 3)
    private String pointName;;
    /**
     * 录入时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelProperty(value = "创建时间",index =9)
    private Date createTime;
}
