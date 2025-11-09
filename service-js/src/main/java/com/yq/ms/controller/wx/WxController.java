package com.yq.ms.controller.wx;

import com.yq.ms.service.wx.WxService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RequestMapping("/wx")
@RestController
public class WxController {

    @Resource
    WxService wxService;
    /**
     * 微信支付回调
     */
    @RequestMapping("/callback")
    public String callback(HttpServletRequest httpServletRequest) {
        return wxService.callback(httpServletRequest);
    }

    /**
     * 微信支付退款回调
     */
    @RequestMapping("/callback/refund")
    public String callbackRefund(HttpServletRequest httpServletRequest) {
        return wxService.callbackRefund(httpServletRequest);
    }

    @RequestMapping("/callback-contest")
    public String callbackContest(HttpServletRequest httpServletRequest) {
        return wxService.callbackContest(httpServletRequest);
    }

    /**
     * 微信支付退款回调
     */
    @RequestMapping("/callback/refundContest")
    public String callbackRefundContest(HttpServletRequest httpServletRequest) {
        return wxService.callbackRefundContest(httpServletRequest);
    }

    @RequestMapping("/callback-activity")
    public String callbackActivity(HttpServletRequest httpServletRequest) {
        return wxService.callbackActivity(httpServletRequest);
    }
}
