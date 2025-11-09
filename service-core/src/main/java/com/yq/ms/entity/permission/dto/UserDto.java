package com.yq.ms.entity.permission.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Data
public class UserDto extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String username;

    private String password;

    private String phone;

    private String nickname;
    private String headPortrait;

    private String mailbox;

    /** 10-总平台超级管理员,20-机构超级管理员,30-用户 */
    private Integer type;

    private String roleId;
    private String roleName;


    private String weChatName;
    private String weChatHeadPortrait;
    /**
     * 登录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date loginTime;

    /**状态:0-正常,1-停用*/
    private Integer state;


    //关联id
    private Long relevanceId;
    private String relevanceName;
    //关联类型
    //1-集团,2-分子公司,3-能源站
    private Integer relevanceType;
    private Integer bmkcs;//报名数
    private Integer cxkcs;//撤销数
}
