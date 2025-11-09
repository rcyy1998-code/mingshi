package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class DynamicInformationVo extends PageVo {

    /**
     * 当月推荐：0-不推荐  1-推荐
     */
    private Integer dytj;

    /**
     * 类型：1-图片 2-视频
     */
    private Integer type;

    /**
     * 动态名称
     */
    private String name;

}
