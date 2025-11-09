package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期信息-关联机构
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_organization")
public class JwSemesterOrganization  extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 学期名称
     * */
    private String name;

    /**
     * 学期id
     */
    private Long semesterId;

    /**
     * 机构id
     */
    private Long organizationId;
    @TableField(exist = false)
    private String organizationName;


    @TableField(exist = false)
    private List<JwSemesterClassroom> list;
}
