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
 * 消息模版
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_basics_message_template")
public class BasicsMessageTemplate extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 消息类型:1-课程报名成功  2-商品购买成功
     */
    private Integer type;

    /**
     * 发送对象:0-用户  1-教师  2-学管师  3-名师  -1-系统
     * */
    private Integer fsdx;

    /**
     * 消息名称
     */
    private String name;

    /**
     * 消息详情
     */
    private String detail;


}
