package com.yq.ms.entity.permission;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
@EqualsAndHashCode(callSuper = false)
@TableName("t_user")
public class User extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String username;
    @TableField(value = "password", select = false)
    private String password;

    private String phone;
    //姓名
    private String nickname;
    //头像
    private String headPortrait;

    //邮箱
    private String mailbox;

    /**
     * 10-管理员，11-平台用户
     * 20-机构管理员  21-机构用户
     * 30-用户
     * */
    private Integer type;

    private String openId;


    private String wechatName;
    private String wechatHeadPortrait;
    /**
     * 登录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date loginTime;

    /**状态:0-正常,1-停用*/
    private Integer state;

    /**机构id*/
    private Long organizationId;
    @TableField(exist = false)
    private String organizationName;
    @TableField(exist = false)
    private Long teacherId;

    private String code;

    @TableField(exist = false)
    private Long roleId;

}
