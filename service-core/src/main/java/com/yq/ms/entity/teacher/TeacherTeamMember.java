package com.yq.ms.entity.teacher;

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
 * 老师-团队成员
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_teacher_team_member")
public class TeacherTeamMember extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 名师id
     */
    private Long msId;

    /**
     * 教师id
     */
    private Long jsId;

    /**
     * 大类id
     */
    private Long jwSpecialityDlId;
    @TableField(exist = false)
    private String jwSpecialityDlName;

    /**
     * 专业id
     */
    private Long jwSpecialityZyId;
    @TableField(exist = false)
    private String jwSpecialityZyName;

    /**
     * 申请资料
     */
    private String sqzl;

    /**
     * 申请文件
     */
    private String sqwj;

    /**
     * 最终审核状态：0-审核中，1-审核通过，2-审核不通过  3-关系解除
     */
    private Integer auditState;

    /**
     * 名师审核状态：0-审核中，1-审核通过，2-审核不通过
     */
    private Integer msAuditState;

    private Long msAuditUserId;

    private Date msAuditTime;

    private String msAuditExplain;

    /**
     * 平台审核状态:0-审核中，1-审核通过，2-审核不通过
     */
    private Integer ptAuditState;

    private Long ptAuditUserId;

    private Date ptAuditTime;

    private String ptAuditExplain;

    /**
     * 1-平台解除关联 2-名师解除 3-教师解除
     * */
    private Integer sqjc;
    /**
     * 申请时间
     * */
    private Date sqsj;
    /**
     * 平台解除审核 0-审核中 1-通过  2-驳回
     */
    private Integer ptJcAuditState;

    private Long ptJcAuditUserId;

    private Date ptJcAuditTime;

    private String ptJcAuditExplain;


    @TableField(exist = false)
    private TeacherInformation js;
    @TableField(exist = false)
    private TeacherInformation ms;
}
