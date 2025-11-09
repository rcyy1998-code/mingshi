package com.yq.ms.entity.basics;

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
 * 基础信息-帮助
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_basics_help")
public class BasicsHelp extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 问题
     */
    private String title;

    /**
     * 答案
     */
    private String details;


}
