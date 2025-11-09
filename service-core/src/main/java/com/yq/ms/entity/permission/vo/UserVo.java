package com.yq.ms.entity.permission.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

import java.util.List;

/**
 * <p>
 * 
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Data
public class UserVo extends PageVo {

    private static final long serialVersionUID = 1L;

    private String username;

    private String password;
    private String newPassword;

    private String phone;

    private String nickname;
    private String headPortrait;

    private String mailbox;

    /** 10-总平台超级管理员,20-管理员,30-用户 */
    private Integer type;
    private List<Integer> types;

    private Long roleId;
    private Integer state;

    private String code;

    //关联组织
    private Long companyId;
    /**
     * 订单状态
     */
    private Integer payment;

    /**
     * 支付方式
     */
    private Integer zfstate;

    private Long activityId;
}
