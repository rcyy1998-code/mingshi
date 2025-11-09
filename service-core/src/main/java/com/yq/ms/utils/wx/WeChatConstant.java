package com.yq.ms.utils.wx;

public class WeChatConstant {
    //微信小程序
    public static class MiniApp {
        public static final String APP_ID = "wxc7d580bb5040c59e";
        public static final String SECRET = "b173a01ef4dccc6099750189ae8048c1";
    }

    //微信支付
    public static class Pay {
        public static final String APP_ID = "wxc7d580bb5040c59e";
        public static final String MCH_ID = "1638071758";//"1615770880";
        public static final String KEY = "a1b112345678iop1lkjhgfdsaqwertyu";//"bIxaet9XJI0AgVh9YugfmSl4dUPmuQMn";
    }

    public static final String URL_ACCESS_TOKEN = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=APPID&secret=APPSECRET";
    public static final String URL_CODE2SESSION = "https://api.weixin.qq.com/sns/jscode2session?appid=APPID&secret=SECRET&js_code=JSCODE&grant_type=authorization_code";
    public static final String URL_WXACODEUNLIMIT = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=ACCESS_TOKEN";
}