package com.yq.ms.utils.wechat.model;

import lombok.Data;

import java.io.Serializable;

@Data
public class MiniAppLoginInfoModel implements Serializable {

    private static final long serialVersionUID = 3023265795426838108L;

    private String openId;
    private String mobile;

}
