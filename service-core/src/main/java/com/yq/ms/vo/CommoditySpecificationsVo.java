package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class CommoditySpecificationsVo extends PageVo {
    /**
     * 商品id
     */
    private Long commodityId;
}
