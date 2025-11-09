package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class CommodityInformationVo extends PageVo {
    private Integer type;
    private Long typeId;
    private Long dlId;
    private Long zyId;
    private Integer zsdx;
    private Long userId;
    private Integer splx;
    private Long teacherId;

    private Integer sjzt;

    private Integer auditState;
}
