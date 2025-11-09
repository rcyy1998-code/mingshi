package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwSemesterCourseKctkXqVo extends PageVo {
    private String phone;
    private String studentName;
    private Long userId;
    private String orderNumber;
}
