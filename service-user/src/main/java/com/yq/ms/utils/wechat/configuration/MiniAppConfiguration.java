package com.yq.ms.utils.wechat.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "wechat.miniapp")
public class MiniAppConfiguration {

    private Boolean enable = true;
    private String appId="wx01a805e3bb591b79";   //"wx2ba3326b494928c7";//"wx01a805e3bb591b79";
    private String appSecret="9a651e508e2d1f0faa60da2313a41780"; //"37cb5f19ec091d74d0d9bc0ab788e90d";  //"329731b193f859cf17fe5bc9a5bba5e9";//"8d2fd484a8edbcde415b9562141434f5";
    private String token;
    private String encodingAesKey;

}
