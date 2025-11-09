package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 赛事动态
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_event_dynamics")
public class EventDynamics extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 0-杯赛   1-联赛
     */
    private Integer dynamicsNum;

    /**
     * 赛事id
     */
    private Long contestId;
    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 关联赛事id
     */
    private Long associationContestId;

    /**
     * 0-赛事动态   1-赛事成果
     */
    private Integer dynamicType;

    /**
     * 动态名称
     */
    private String dynamicName;

    /**
     * 展示图片
     */
    private String exporePhoto;

    /**
     * 0-当月推荐  1-当月不推荐
     */
    private Integer isMonthRecommend;

    /**
     * 推荐banner
     */
    private String recommendBanner;

    /**
     * 内容
     */
    private String content;

    /**
     * 地址设置
     */
    private String addressUrl;

    /**
     * 0-待审核  1-通过  2-拒绝
     */
    private Integer examine;

    /**
     * 拒绝理由
     */
    private String refuseResult;
    /**
     * 视频地址
     */
    private String video;

    /**
     * 所属赛事
     */
    @TableField(exist = false)
    private String contestName;

    /**
     * 机构名
     */
    @TableField(exist = false)
    private String organName;
    /**
     * 浏览量
     */
    private Long pageView;
    /**
     * 点赞数
     */
    @TableField(exist = false)
    private Long dzNum;
    /**
     * 转发数
     */
    @TableField(exist = false)
    private Long zfNum;

    /**
     * 0-未收藏  1-已收藏
     */
    @TableField(exist = false)
    private Integer isSC;

    /**
     * 0-未点赞  1-点赞
     */
    @TableField(exist = false)
    private Integer isDZ;
    /**
     * 收藏数
     */
    @TableField(exist = false)
    private Integer scNum;
}
