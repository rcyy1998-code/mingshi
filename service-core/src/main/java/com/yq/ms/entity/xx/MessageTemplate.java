package com.yq.ms.entity.xx;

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
 * 消息模版更新版
 * </p>
 *
 * @author zh
 * @since 2024-09-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_message_template")
public class MessageTemplate extends BaseEntity {


    /**
     * 消息名称
     */
    private String name;

    /**
     * 消息详情
     */
    private String detail;

    /**
     * 消息发送人  -1-系统消息
     */
    private Integer sent;

    /**
     * 消息类型：1-课程购买提醒  2-商品购买提醒
     */
    private Integer type;

    /**
     * 消息类型名称
     */
    private String typeName;


}
