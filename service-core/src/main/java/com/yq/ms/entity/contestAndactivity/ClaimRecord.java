package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 领取记录
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_claim_record")
public class ClaimRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 收件人姓名
     */
    private String receiveName;

    /**
     * 收件人电话
     */
    private String receivePhone;

    /**
     * 收件人地址
     */
    private String receiveAddress;

    /**
     * 现场或者邮寄   0-现场  1-邮寄
     */
    private Integer isSceneEmail;

    /**
     * 现场领取所在区
     */
    private String sceneArea;

    /**
     * 报名表id
     */
    private Long contentFormId;

    /**
     * 现场领取地址
     */
    private String sceneAddress;
    /**
     * 奖励id
     */
    private Long  meritId;
    /**
     * 电话
     */
    @TableField(exist = false)
    private String phone;

    /**
     * 姓名
     */
    @TableField(exist = false)
    private String stuName;

    /**
     * 赛事名
     */
    @TableField(exist = false)
    private String contestName;

    /**
     * 签到号码
     */
    @TableField(exist = false)
    private String attendanceNum;

    /**
     * 赛点id
     */
    @TableField(exist = false)
    private Long pointId;
}
