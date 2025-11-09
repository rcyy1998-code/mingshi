package com.yq.ms.utils.wechat.model;


import lombok.Data;

import java.io.Serializable;

/**
 * 小程序登陆对象
 */
@Data
public class MiniAppLoginModel implements Serializable {

    private static final long serialVersionUID = 3681827649106333972L;

    private Long id;
    private String avatar;
    private String nickname;
    private String cloudID;
    private String code;
    private String encryptedData;
    private String errMsg;
    private String iv;
    private String ip;

    private String wechatHeadPortrait;
}
