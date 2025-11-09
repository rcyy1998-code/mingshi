package com.yq.ms.entity.common;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
public class PageVo {
    private Long id;
    private Integer page=1;
    private Integer size=10;
    private String like;
    private Integer type;
    /**机构id*/
    private Long organizationId;
    private Long createUserId;
    private Integer state;
    private Integer auditState;
    private Long pId;
    private Long parentId;

    /**
     * 开始时间
     * */
    @JSONField(format ="yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginTime;
    /**
     * 结束时间
     * */
    @JSONField(format ="yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overTime;
}
