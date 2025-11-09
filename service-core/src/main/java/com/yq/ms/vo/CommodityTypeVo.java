package com.yq.ms.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class CommodityTypeVo extends PageVo {

    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 名称
     */
    private String name;

    /**
     * 类型：1-考级商品 2-教辅商品  3-其它商品
     */
    private Integer type;

    /**
     * 大类id
     */
    private Long dlId;

    /**
     * 专业id
     */
    private Long zyId;
}
