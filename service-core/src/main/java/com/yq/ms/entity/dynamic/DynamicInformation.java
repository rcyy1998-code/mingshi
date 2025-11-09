package com.yq.ms.entity.dynamic;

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

/**
 * <p>
 * 动态-动态信息
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_dynamic_information")
public class DynamicInformation extends BaseEntity {

    private static final long serialVersionUID = 1L;


    private Long organizationId;
    /**
     * 图片
     */
    private String img;

    /**
     * 类型：1-图片 2-视频
     */
    private Integer type;

    /**
     * 动态名称
     */
    private String name;

    /**
     * 当月推荐：0-不推荐  1-推荐
     */
    private Integer dytj;

    /**
     * 推荐banner
     */
    private String banner;

    /**
     * 视频地址
     */
    private String videoUrl;

    /**
     * 内容
     */
    private String details;

    private Integer auditState;

    private Long auditUserId;

    private Date auditTime;

    private String auditExplain;

    private Integer newest;

    private Long uniqueId;
    /**
     * 查看次数
     */
    private Integer ckcs;
    /**
     * 转发次数
     */
    private Integer zfcs;

    @TableField(exist = false)
    private List<DynamicAddress> list;

    @TableField(exist = false)
    private Integer dz;
    @TableField(exist = false)
    private Long dzsl;
    @TableField(exist = false)
    private Integer sc;
    @TableField(exist = false)
    private Long scsl;
}
