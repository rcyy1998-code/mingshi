package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class OrganizationVo extends PageVo {

    /**
     * 阵地账号
     */
    private String zdzh;
    private String name;
    private Integer auditState;
    /**
     * 所属区域id
     */
    private Long regionId;
}
