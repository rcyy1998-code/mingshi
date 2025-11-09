package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 学员/团长打分表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_scoring")
public class Scoring extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 赛事类型  0-杯赛  1-联赛
     */
    private Integer contestType;

    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 1-团体  2-个人
     */
    private Integer entryType;

    /**
     * 团长/学员id
     */
    private Long userId;

    /**
     * 扩展id
     */
    private Long extendId;

    /**
     * 团长/学员姓名
     */
    private String stuName;

    /**
     * 团长/学员d电话
     */
    private String stuPhone;

    /**
     * 签到号码
     */
    private String signInNumber;

    /**
     * 是否设置分组  0-未设置  1-已设置
     */
    private Integer isGroup;

    /**
     * 打分方式
     */
    private Integer judgeType;

    /**
     * 分组考场id
     */
    private Long roomId;

    /**
     * 0-待操作  1-晋级  2-淘汰
     */
    private Integer promotionElimination;


}
