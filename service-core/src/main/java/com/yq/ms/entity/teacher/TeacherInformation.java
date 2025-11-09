package com.yq.ms.entity.teacher;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 老师信息
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_teacher_information")
public class TeacherInformation extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 类型：1-教师，2-学管师，3-名师
     */
    private Integer type;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别:0女, 1男
     */
    private Integer gender;

    /**
     * 身份证
     */
    private String idCard;

    /**
     * 出身年月
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date csny;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 民族
     */
    private String mz;

    /**
     * 政治面貌
     */
    private String zzmm;

    /**
     * 毕业院校
     */
    private String byyx;

    /**
     * 专业
     */
    private String zy;

    /**
     * 毕业时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bysj;

    /**
     * 教师教龄
     */
    private Integer jsjl;

    /**
     * 学历
     */
    private String education;

    /**
     *  关联身份
     * */
    private String glsf;
    /**
     * 毕业证
     */
    private String byz;

    /**
     * 形象照
     */
    private String xxz;

    /**
     * 教师等级
     */
    private String jsdj;

    /**
     * 等级证书
     */
    private String djzs;

    /**
     * 聘任开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date prkssj;

    /**
     * 聘任结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date prjssj;

    /**
     * 状态：0-上班中，1-已离职，2-已辞退  null-审核中
     */
    private Integer state;

    private Integer auditState;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    private Long auditUserId;
    @TableField(exist = false)
    private String auditUserName;

    private String auditExplain;

    /**
     * 是否最新:1-最新 0-审核版本
     */
    private Integer newest;

    /**
     * 唯一标识
     */
    private Long uniqueId;

    /**
     * 机构id
     */
    private Long organizationId;
    @TableField(exist = false)
    private String organizationName;


    @TableField(exist = false)
    private List<TeacherJwSpeciality> list;

    /**
     * 上次登录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date scdlsj;

    /**
     * 开始时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginTime;

    /**
     * 结束时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overTime;


    @TableField(exist = false)
    private String s2;

    /**
     * 大类id
     */
    @TableField(exist = false)
    private String jwSpecialityDlName;

    /**
     * 专业id
     */
    @TableField(exist = false)
    private String jwSpecialityZyName;
    @TableField(exist = false)
    private String zgzc;
    @TableField(exist = false)
    private String msName;


    @TableField(exist = false)
    private Long teacherId;
    @TableField(exist = false)
    private String organizationPhone;
    /**
     * 申请理由
     * */
    @TableField(exist = false)
    private String sqly;

    @TableField(exist = false)
    private Long qxjssl;


    /**
     * 课程数量
     */
    @TableField(exist = false)
    private Long kcSum;
    /**
     * 赛事数量
     */
    @TableField(exist = false)
    private Long ssSum;
    /**
     * 活动数量
     */
    @TableField(exist = false)
    private Long hdSum;
    /**
     * 阵地数量
     */
    @TableField(exist = false)
    private Long zdSum;
    /**
     * 名师数量
     */
    @TableField(exist = false)
    private Long msSum;
    /**
     * 教师数量
     */
    @TableField(exist = false)
    private Long jsSum;
    @TableField(exist = false)
    private Long xgskcSum;


    /**
     * 专业职称
     */
    private String zyzc;
}
