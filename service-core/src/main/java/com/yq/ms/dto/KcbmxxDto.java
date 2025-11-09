package com.yq.ms.dto;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ExcelIgnoreUnannotated
public class KcbmxxDto {
    private Long id;
    @ExcelProperty(value = "所属大类",index = 2)
    private String dlName;
    @ExcelProperty(value = "所属专业",index = 3)
    private String zyName;
    private String bxName;
    private Long courseId;
    private Long semesterId;
    private Long organizationId;

    @ExcelProperty(value = "阵地名称",index = 0)
    private String organizationName;
    @ExcelProperty(value = "课程",index = 4)
    private String courseName;
    @ExcelProperty(value = "所属学期",index = 1)
    private String semesterName;
    @ExcelProperty(value = "教师",index = 5)
    private String teacherName;

    @ExcelProperty(value = "报名学员",index = 6)
    private String studentName;
    /**
     * 支付方式：1-微信，2-支付宝，3-线下支付  9-免费
     */
    private Integer payType;
    /**
     * 类型：
     * 0-待发货
     * 1-待收货
     * 2-已收货
     * 11-用户发起退货
     * 12-用户发起换货
     * 13-用户发起仅退款
     * 21-平台同意退货
     * 22-平台同意换货
     * 23-平台同意退款
     * 31-用户上传运单号（退货）
     * 32-用户上传运单号（换货）
     * 41-平台收到货物，并退款（退货）
     * 42-平台收到货物（换货）
     * 52-平台上传运单号（换货）
     * 61-线下退货退款（退货）
     * 62-线下换货（换货）
     * 91-平台拒绝退货
     * 92-平台拒绝换货
     * 93-平台拒绝退款
     * 99-平台确认退款完成
     * 100-用户确认收货
     * 101-用户取消退货
     * 102-用户取消换货
     * 999-已失效
     */
    private Integer orderState;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date bmsj;
    @ExcelProperty(value = "课程课次",index = 7)
    private Integer zkc;
    private Integer gender;
    private Integer age;
    private Integer yskc;
    private String wechatName;
    @ExcelProperty(value = "联系电话",index = 6)
    private String phone;
    private String xxqrr;
    /**
     * 是否退款:0-否，1-是
     */
    private Integer isRefund;
    private Integer auditState;
    private Long orderId;//订单id
    //1-待处理  2-已退款  3-已调课 4-等待线上补交费用
    @TableField(exist = false)
    private Integer kczt;
    private Integer sykc;

    /**
     * 线下支付的确认人
     */
    private String xxzfqrrUserName;
    /**
     * 备注
     */
    private String xxzfbz;
    @ExcelProperty(value = "报名费用",index = 8)
    private BigDecimal payCash;//金额
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date zfsjTime;//支付时间


    /**
     * 录入时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 录入时间
     */
    @ExcelProperty(value = "报名时间",index = 11)
    private String createTime1;
    @ExcelProperty(value = "订单状态",index = 9)
    private String ddzt;
    @ExcelProperty(value = "支付方式",index = 10)
    private String zffs;
}
