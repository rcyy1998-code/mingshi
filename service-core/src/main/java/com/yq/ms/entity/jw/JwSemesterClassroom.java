package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-学期信息-关联教室
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_classroom")
public class JwSemesterClassroom  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 学期id
     */
    private Long semesterId;

    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 教室id
     */
    private Long classroomId;

    /**
     * 状态：0-未完成排课，1-完成排课
     * */
    private Integer state;

    @TableField(exist = false)
    private String classroomName;

}
