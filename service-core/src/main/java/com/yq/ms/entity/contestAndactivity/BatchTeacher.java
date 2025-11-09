package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 教师批量上传数据
 * </p>
 *
 * @author shenyuqing
 * @since 2024-08-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_batch_teacher")
public class BatchTeacher extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 教师名
     */
    private String teacherName;

    /**
     * 教师id
     */
    private Long teacherId;

    /**
     * 电话
     */
    private String phone;

    /**
     * 阵地id
     */
    private Long positionId;

    /**
     * 阵地名
     */
    private String positionName;
    /**
     * 是否已经导入   0-未导入   1-已经导入
     */
    private Integer isExcel;
    /**
     * 1-个人  2-团队
     */
    private Integer entryType;
    /**
     * 文件名
     */
    private String filename;
    /**
     * 赛事名
     */
    private String contestName;
}
