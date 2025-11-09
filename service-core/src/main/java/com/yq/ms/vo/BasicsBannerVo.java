package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class BasicsBannerVo extends PageVo {


    /**
     * 名称
     */
    private String name;

    /**
     * 位置:1-赛事  2-活动  3-首页
     */
    private Integer wz;
}
