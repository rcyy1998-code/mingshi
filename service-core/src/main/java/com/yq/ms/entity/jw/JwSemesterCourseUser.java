package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.math.BigDecimal;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-学期-课程-学员
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_user")
public class JwSemesterCourseUser  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 学期id
     */
    private Long semesterId;
    /**
     * 学期名
     */
    @TableField(exist = false)
    private String semesterName;

    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 课程id
     */
    private Long courseId;

    /**
     * 课程名
     */
    @TableField(exist = false)
    private String courseName;
    /**
     * 用户id
     */
    private Long userId;

    /**
     * 学员id
     */
    private Long studentId;

    /**
     * 状态：0-未支付  1-正常
     */
    private Integer state;

    /**
     * 调课状态： null-未处理  1-退款  2-调课
     * */
    private Integer tkzt;
    /**
     * 退款状态
     * */
    @TableField(exist = false)
    private Integer auditState;

    /**
     * 订单id
     * */
    private Long orderId;

    /**
     * 大类名
     */
    @TableField(exist = false)
    private String DLName;

    /**
     * 专业名
     */
    @TableField(exist = false)
    private String ZYName;

    /**
     * 班型名
     */
    @TableField(exist = false)
    private String BXName;

    /**
     * 报名学员名
     */
    @TableField(exist = false)
    private String stuName;

    /**
     * 报名学员电话
     */
    @TableField(exist = false)
    private String phone;

    /**
     * 报名费用
     */
    @TableField(exist = false)
    private BigDecimal fee;

    @TableField(exist = false)
    private String name;
    /**
     * 备注
     */
    @TableField(exist = false)
    private String xxzfbz;

    @TableField(exist = false)
    private Integer type;
    @TableField(exist = false)
    private List<Long> studentIds;
}
