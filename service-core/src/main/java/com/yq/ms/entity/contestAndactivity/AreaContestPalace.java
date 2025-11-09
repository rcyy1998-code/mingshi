package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 赛区关联地区或者少年宫表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_area_contest_palace")
public class AreaContestPalace extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 地区id
     */
    private String areaId;

    /**
     * 赛事id
     */
    private Long zoneId;

    /**
     * 报名赛区名称
     */
    private String entryAreaName;

    /**
     * 少年宫id
     */
    private String palaceId;
    /**
     * 0-地区  1-少年宫
     */
    private Integer areaOrPlace;

    /**
     * 地区id数组
     */
    @TableField(exist = false)
    private List<Long> areaIds;

    /**
     * 地区组
     */
    @TableField(exist = false)
    private List<AreaArea> areaAreas;

    @TableField(exist = false)
    private Long  oneId;
}
