package com.yq.ms.entity.jw;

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
 * 教务-教室管理
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_classroom")
public class JwClassroom extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 名称
     */
    private String name;

    /**
     * 容纳人数
     */
    private Integer rnrs;
    /**
     * 备注
     */
    private String remarks;


}
