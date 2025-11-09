package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class StudentVo extends PageVo {
    /**
     * 学员姓名
     */
    private String username;

    /**
     * 学员手机号
     */
    private String mobile;

    private Integer sex;
}
