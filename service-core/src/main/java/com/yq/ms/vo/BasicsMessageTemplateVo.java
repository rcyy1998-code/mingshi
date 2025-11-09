package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class BasicsMessageTemplateVo extends PageVo {

    /**
     * 发送对象:0-用户  1-教师  2-学管师  3-名师  -1-系统
     * */
    private Integer fsdx;
}
