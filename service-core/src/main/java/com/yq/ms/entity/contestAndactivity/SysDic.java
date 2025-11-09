package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 字典库
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_sys_dic")
public class SysDic extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 报名字段
     */
    private String entryStr;

    /**
     * 所填参数
     */
    @TableField(exist = false)
    private String parameter;

    /**
     * 0-单选  1-文本框 2-下拉框 3-图片
     */
    private Integer type;

    /**
     * 备注描述
     */
    private String remark;

    /**
     * 是否必须  0-必填  1-非必填 
     */
    private Integer isMust;

    /**
     * 是否可编辑   0-可  1-不可
     */
    private Integer isEdt;

    /**
     * 排序，越小越在前面
     */
    private Integer sortNum;
    /**
     *  比赛、活动模版排序,越小越在上面
     */
    private Integer modelSort;
    /**
     * 用于活动还是赛事还是全部  0-赛事  1-活动  2-全部
     */
    private Integer userType;

    /**
     * 是否选择  0-未选  1-已选
     */
    @TableField(exist = false)
    private Integer isSelect;

    @TableField(exist = false)
    private List<SysDicData> children;
}
