package com.yq.ms.entity.contestAndactivity;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.w3c.dom.Text;

/**
 * <p>
 * 比赛报名模版表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_enrty_competition_model")
public class EnrtyCompetitionModel extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 赛事报名表名称
     */
    private String competitionName;

    /**
     * 报名表模版
     */
    private String form;
    /**
     * 报名表子模版表
     */
    private String formZi;

    /**
     * 0-赛事 1-活动
     */
    private Integer type;

    @TableField(exist = false)
    private List<SysDic> models;
}
