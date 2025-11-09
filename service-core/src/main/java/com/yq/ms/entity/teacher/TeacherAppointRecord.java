package com.yq.ms.entity.teacher;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 老师-聘任记录
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_teacher_appoint_record")
public class TeacherAppointRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;


    private Long teacherId;
    /**
     * 状态：0-上班中，1-已离职，2-已辞退
     */
    private Integer state;

    /**
     * 理由
     */
    private String reason;

    @TableField(exist = false)
    private String organizationName;

    @TableField(exist = false)
    private String nickname;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(exist = false)
    private Date cjsj;

}
