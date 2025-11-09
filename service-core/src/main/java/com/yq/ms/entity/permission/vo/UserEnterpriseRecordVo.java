package com.yq.ms.entity.permission.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class UserEnterpriseRecordVo extends PageVo {

    /**
     * 企业名称
     */
    private String legalName;

    /**
     * 法人联系电话
     */
    private String legalPersonPhone;

    /**
     * 0-待审核;1-审核通过;2-审核拒绝
     */
    private Integer state;

}
