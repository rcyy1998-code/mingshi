package com.yq.ms.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderDetailsVo {
    private Long id;
    private Long studentId;
    private Integer number;
    /**
     * 规格id
     */
    private Long specificationsId;
}
