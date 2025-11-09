package com.yq.ms.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class TeacherInformationVo extends PageVo {
    private String name;
    private String phone;

    /**
     * 大类id
     */
    private Long jwSpecialityDlId;

    /**
     * 专业id
     */
    private Long jwSpecialityZyId;
    private Long organizationId;
    /**
     * 1-师资管理
     * */
    private Integer lblx;

    private Integer zcxgs;

    private Long teachersId;
}
