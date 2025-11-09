package com.yq.ms.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class OrderDaochuDto {
    private String id;
    /**
     * 类型名称
     */
    @ExcelProperty(value = "商品类型")
    private String typeName;
    /**
     * 商品分类
     */
    @ExcelProperty(value = "商品分类")
    private String spfl;
    @ExcelProperty(value = "商品名称")
    private String name;

    @ExcelProperty(value = "支付费用")
    private BigDecimal payCash;
    @TableField(exist = false)
    @ExcelProperty(value = "等级")
    private String specificationsName;

    /**
     * 用户名称
     */
    @ExcelProperty(value = "用户名称")
    private String userName;
    /**
     * 学员名称
     */
    @ExcelProperty(value = "学员/老师名称")
    private String studentName;
    @ExcelProperty(value = "用户手机号")
    private String userPhone;

    /**
     * 支付时间
     */
    @ExcelProperty(value = "支付时间")
    private String zfsjTime;

    /**
     * 订单状态
     */
    @ExcelProperty(value = "订单状态")
    private String orderState;


}
