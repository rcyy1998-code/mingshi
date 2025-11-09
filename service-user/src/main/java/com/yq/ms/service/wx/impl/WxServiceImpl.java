package com.yq.ms.service.wx.impl;

import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.basics.BasicsMessageTemplate;
import com.yq.ms.entity.basics.UserMessage;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.ContestFormTeam;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderDetails;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.basics.BasicsMessageTemplateMapper;
import com.yq.ms.mapper.basics.UserMessageMapper;
import com.yq.ms.mapper.commodity.CommodityInformationMapper;
import com.yq.ms.mapper.contestAndactivity.ContestFormTeamMapper;
import com.yq.ms.mapper.contestAndactivity.ContestMapper;
import com.yq.ms.mapper.contestAndactivity.ContestResultMapper;
import com.yq.ms.mapper.contestAndactivity.StudentRegistrationMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.order.OrderDetailsMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.service.wx.WxService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.wx.MyWXPayConfig;
import com.yq.ms.utils.wx.WXPay;
import com.yq.ms.utils.wx.WXPayUtil;
import com.yq.ms.utils.wx.WeChatConstant;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.*;

@Service
@Transactional
@Slf4j
public class WxServiceImpl implements WxService {
    private static final Logger logger = LoggerFactory.getLogger(WxServiceImpl.class);
    @Resource
    OrderMapper orderMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Resource
    UserMapper userMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    ContestResultMapper contestResultMapper;
    @Resource
    OrderDetailsMapper orderDetailsMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMpper;
    @Resource
    BasicsMessageTemplateMapper basicsMessageTemplateMapper;
    @Resource
    UserMessageMapper userMessageMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    CommodityInformationMapper commodityInformationMapper;
    @Resource
    ContestFormTeamMapper contestFormTeamMapper;
    @Override
    public String callback(HttpServletRequest request) {
        try {
            String xml = IOUtils.toString(request.getInputStream(), String.valueOf(StandardCharsets.UTF_8));
            Map<String, String> notifyMap = WXPayUtil.xmlToMap(xml);
            MyWXPayConfig myWXPayConfig = new MyWXPayConfig();
            WXPay wxPay = new WXPay(myWXPayConfig);
            if (wxPay.isPayResultNotifySignatureValid(notifyMap)) {
                // 签名正确
                // 注意特殊情况：订单已经退款，但收到了支付结果成功的通知，不应把商户侧订单状态从退款改成支付成功
                String openId = notifyMap.get("openid");
                //订单号
                String outTradeNo = notifyMap.get("out_trade_no");
                //交易号
                String transactionId = notifyMap.get("transaction_id");
                String tradeType = notifyMap.get("trade_type");
                String return_code = notifyMap.get("return_code");
                String result_code = notifyMap.get("result_code");
                if (!"SUCCESS".equals(return_code) || !"SUCCESS".equals(result_code)){
                    return WXPayUtil.NOTIFY_SUCCESS();
                }
                //支付的总金额
                double totalFee = WXPayUtil.fenToYuan(Integer.valueOf(notifyMap.get("total_fee")));

                this.zfcgcz(outTradeNo,1);

                return WXPayUtil.NOTIFY_SUCCESS();
            } else {
                // 签名错误，如果数据里没有sign字段，也认为是签名错误
//                log.error("签名错误");
                return WXPayUtil.NOTIFY_FAIL("FAIL");
            }
        } catch (Exception e) {
//            log.error("微信回调结果异常,异常原因{}", e.getMessage());
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return WXPayUtil.NOTIFY_FAIL(e.getMessage());
        }
    }

    @Override
    public String callbackRefund(HttpServletRequest request) {
        try {
            String xml = IOUtils.toString(request.getInputStream(), String.valueOf(StandardCharsets.UTF_8));
            Map<String, String> notifyMap = WXPayUtil.xmlToMap(xml);
            String reqInfo = notifyMap.get("req_info");
//            if (reqInfo != null) {
//                reqInfo = AESUtil.wxPayDecrypt(reqInfo, WeChatConstant.Pay.KEY);
//                Map<String, String> reqInfoMap = WXPayUtil.xmlToMap(reqInfo);
//                log.info("微信退款回调参数 => " + reqInfoMap);
//                return WXPayUtil.NOTIFY_SUCCESS();
//            }
            return WXPayUtil.NOTIFY_FAIL("FAIL");
        } catch (Exception e) {
//            log.error("微信退款回调结果异常,异常原因:{}", e.getMessage());
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return WXPayUtil.NOTIFY_FAIL(e.getMessage());
        }
    }

    @Override
    public String callbackContest(HttpServletRequest request) {
        try {
            String xml = IOUtils.toString(request.getInputStream(), String.valueOf(StandardCharsets.UTF_8));
            Map<String, String> notifyMap = WXPayUtil.xmlToMap(xml);
            MyWXPayConfig myWXPayConfig = new MyWXPayConfig();
            WXPay wxPay = new WXPay(myWXPayConfig);
            if (wxPay.isPayResultNotifySignatureValid(notifyMap)) {
                // 签名正确
                // 注意特殊情况：订单已经退款，但收到了支付结果成功的通知，不应把商户侧订单状态从退款改成支付成功
                String openId = notifyMap.get("openid");
                //订单号
                String outTradeNo = notifyMap.get("out_trade_no");
                //交易号
                String transactionId = notifyMap.get("transaction_id");
                String tradeType = notifyMap.get("trade_type");
                String return_code = notifyMap.get("return_code");
                String result_code = notifyMap.get("result_code");
                if (!"SUCCESS".equals(return_code) || !"SUCCESS".equals(result_code)){
                    return WXPayUtil.NOTIFY_SUCCESS();
                }
                //支付的总金额
                double totalFee = WXPayUtil.fenToYuan(Integer.valueOf(notifyMap.get("total_fee")));

                QueryWrapper<StudentRegistration> queryWrapper=new QueryWrapper<>();
                QueryWrapper<StudentRegistration> wrapper = queryWrapper.eq("order_code", outTradeNo);
                StudentRegistration registration = studentRegistrationMapper.selectOne(wrapper);
                registration.setFeeExamine(1);
                registration.setPaymentDate(new Date());
                studentRegistrationMapper.updateById(registration);
                return WXPayUtil.NOTIFY_SUCCESS();
            } else {
                // 签名错误，如果数据里没有sign字段，也认为是签名错误
//                log.error("签名错误");
                return WXPayUtil.NOTIFY_FAIL("FAIL");
            }
        } catch (Exception e) {
//            log.error("微信回调结果异常,异常原因{}", e.getMessage());
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return WXPayUtil.NOTIFY_FAIL(e.getMessage());
        }
    }

    @Override
    public String callbackRefundContest(HttpServletRequest request) {
        try {
            String xml = IOUtils.toString(request.getInputStream(), String.valueOf(StandardCharsets.UTF_8));
            Map<String, String> notifyMap = WXPayUtil.xmlToMap(xml);
            //订单号
            String outTradeNo = notifyMap.get("out_trade_no");
            StudentRegistration registration = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
                    .eq("order_code", outTradeNo));
            Contest contest = contestMapper.selectById(registration.getContestId());
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.selectById(contest.getCreateUserId());
            MyWXPayConfig myWXPayConfig = new MyWXPayConfig();
            myWXPayConfig.setAppID(organizationPayConfig.getAppId());
            myWXPayConfig.setKey(organizationPayConfig.getKeyId());
            myWXPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(myWXPayConfig);
            log.info("微信退款回调参数->" + notifyMap);
            if (wxPay.isResponseSignatureValid(notifyMap)) {

                // 签名正确
                // 注意特殊情况：订单已经退款，但收到了支付结果成功的通知，不应把商户侧订单状态从退款改成支付成功
                String openId = notifyMap.get("openid");

                //交易号
                String transactionId = notifyMap.get("transaction_id");
                //订单金额
                double fee = WXPayUtil.fenToYuan(Integer.valueOf(notifyMap.get("total_fee")));
                double refundFee = WXPayUtil.fenToYuan(Integer.valueOf(notifyMap.get("refund_fee")));
                registration.setFeeExamine(3);
                registration.setRefundFee(new BigDecimal(refundFee));
                registration.setRefundType(0);
                registration.setExamine(2);
                registration.setRefundDate(new Date());
                studentRegistrationMapper.updateById(registration);
                if (registration.getEntryType()==2&&!Objects.isNull(registration.getTeamId())){
                    contestFormTeamMapper.delete(new QueryWrapper<ContestFormTeam>()
                            .eq("team_id",registration.getTeamId()));
                }
                if (Objects.isNull(registration.getActivityId()))
                contestResultMapper.delete(new QueryWrapper<ContestResult>()
                        .eq("contest_form_id", registration.getId())
                        .eq("contest_id", registration.getContestId()));
            } else {
                // 签名错误，如果数据里没有sign字段，也认为是签名错误
                log.error("签名错误");
            }
            return WXPayUtil.NOTIFY_FAIL("FAIL");
        } catch (Exception e) {
            log.error("微信退款回调结果异常,异常原因:{}", e.getMessage());
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return WXPayUtil.NOTIFY_FAIL(e.getMessage());
        }
//            String reqInfo = notifyMap.get("req_info");
////            if (reqInfo != null) {
////                reqInfo = AESUtil.wxPayDecrypt(reqInfo, WeChatConstant.Pay.KEY);
////                Map<String, String> reqInfoMap = WXPayUtil.xmlToMap(reqInfo);
////                log.info("微信退款回调参数 => " + reqInfoMap);
////                return WXPayUtil.NOTIFY_SUCCESS();
////            }
//            return WXPayUtil.NOTIFY_FAIL("FAIL");
//        } catch (Exception e) {
////            log.error("微信退款回调结果异常,异常原因:{}", e.getMessage());
//            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
//            return WXPayUtil.NOTIFY_FAIL(e.getMessage());
//        }
    }

    @Override
    public String callbackActivity(HttpServletRequest request) {
        try {
            String xml = IOUtils.toString(request.getInputStream(), String.valueOf(StandardCharsets.UTF_8));
            Map<String, String> notifyMap = WXPayUtil.xmlToMap(xml);
            MyWXPayConfig myWXPayConfig = new MyWXPayConfig();
            WXPay wxPay = new WXPay(myWXPayConfig);
            if (wxPay.isPayResultNotifySignatureValid(notifyMap)) {
                // 签名正确
                // 注意特殊情况：订单已经退款，但收到了支付结果成功的通知，不应把商户侧订单状态从退款改成支付成功
                String openId = notifyMap.get("openid");
                //订单号
                String outTradeNo = notifyMap.get("out_trade_no");
                //交易号
                String transactionId = notifyMap.get("transaction_id");
                String tradeType = notifyMap.get("trade_type");
                String return_code = notifyMap.get("return_code");
                String result_code = notifyMap.get("result_code");
                if (!"SUCCESS".equals(return_code) || !"SUCCESS".equals(result_code)){
                    return WXPayUtil.NOTIFY_SUCCESS();
                }
                //支付的总金额
                double totalFee = WXPayUtil.fenToYuan(Integer.valueOf(notifyMap.get("total_fee")));
                QueryWrapper<StudentRegistration> queryWrapper=new QueryWrapper<>();
                QueryWrapper<StudentRegistration> wrapper = queryWrapper.eq("order_code", outTradeNo);
                StudentRegistration registration = studentRegistrationMapper.selectOne(wrapper);
                registration.setFeeExamine(1);
                registration.setPaymentDate(new Date());
                studentRegistrationMapper.updateById(registration);
                return WXPayUtil.NOTIFY_SUCCESS();
            } else {
                // 签名错误，如果数据里没有sign字段，也认为是签名错误
//                log.error("签名错误");
                return WXPayUtil.NOTIFY_FAIL("FAIL");
            }
        } catch (Exception e) {
//            log.error("微信回调结果异常,异常原因{}", e.getMessage());
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return WXPayUtil.NOTIFY_FAIL(e.getMessage());
        }
    }

    @Override
    public void zfcgcz(String orderCode,Integer payType) {
        QueryWrapper<Order> queryWrapper=new QueryWrapper<>();
        QueryWrapper<Order> order_number = queryWrapper.eq("order_code", orderCode);
        List<Order> orders = orderMapper.selectList(order_number);
        for (int m = 0; m < orders.size(); m++) {
            Order order = orders.get(m);
            if (order!=null){
                String spmc="";
                Long courseId=null;
                order.setPayState(1);
                order.setOrderState(0);
                order.setPayType(payType);
                if (order.getType()!=4){
                    order.setSfwc(1);
                    order.setOrderState(2);
                }
                if (order.getType()==2){
                    QueryWrapper<OrderDetails> queryWrapper1=new QueryWrapper<>();
                    queryWrapper1.eq("order_id",order.getId());
                    List<OrderDetails> orderDetails = orderDetailsMapper.selectList(queryWrapper1);

                    for (int i = 0; i < orderDetails.size(); i++) {
                        OrderDetails orderDetails1 = orderDetails.get(i);
                        JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(orderDetails.get(i).getGlId());
                        QueryWrapper<JwSemesterCourseUser> queryWrapper2=new QueryWrapper<>();
                        queryWrapper2.eq("order_id",order.getId());
                        JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMpper.selectOne(queryWrapper2);
                        jwSemesterCourseUser.setState(1);
                        jwSemesterCourseUserMpper.updateById(jwSemesterCourseUser);
//                        JwSemesterCourseUser jwSemesterCourseUser=new JwSemesterCourseUser();
//                        jwSemesterCourseUser.setSemesterId(jwSemesterCourse.getSemesterId());
//                        jwSemesterCourseUser.setOrganizationId(jwSemesterCourse.getOrganizationId());
//                        jwSemesterCourseUser.setCourseId(jwSemesterCourse.getCourseId());
//                        jwSemesterCourseUser.setUserId(order.getUserId());
//                        jwSemesterCourseUser.setStudentId(orderDetails.get(i).getStudentId());
//                        jwSemesterCourseUser.setState(1);
//                        jwSemesterCourseUser.setOrderId(order.getId());
//                        jwSemesterCourseUserMpper.insert(jwSemesterCourseUser);

                        courseId=jwSemesterCourseUser.getCourseId();
                    }
                }else if (order.getType()==4) {

                    order.setOrderState(0);
                }else if (order.getType()==5){
                    QueryWrapper<OrderDetails> queryWrapper1=new QueryWrapper<>();
                    queryWrapper1.eq("order_id",order.getId());
                    List<OrderDetails> orderDetails = orderDetailsMapper.selectList(queryWrapper1);
                    for (int i = 0; i < orderDetails.size(); i++) {
                        OrderDetails orderDetails1 = orderDetails.get(i);
                        orderDetails1.setSxsj(DateTimeUtil.getDateAfter(new Date(),orderDetails1.getYxts()));
                        orderDetailsMapper.updateById(orderDetails1);
                    }

                }
                order.setZfsjTime(new Date());
                orderMapper.updateById(order);

                try{

                    if (order.getType()==3 || order.getType()==4 || order.getType()==5){
                        QueryWrapper<OrderDetails> queryWrapper1=new QueryWrapper<>();
                        queryWrapper1.eq("order_id",order.getId());
                        List<OrderDetails> orderDetails = orderDetailsMapper.selectList(queryWrapper1);
                        for (int i = 0; i < orderDetails.size(); i++) {
                            OrderDetails orderDetails1 = orderDetails.get(i);
                            CommodityInformation information = commodityInformationMapper.selectById(orderDetails1.getGlId());
                            if (information!=null){
                                spmc=information.getName();
                            }
                        }

                    }else if (order.getType()==2){
                        JwCourse course = jwCourseMapper.selectById(courseId);
                        if (course!=null){
                            spmc=course.getName();
                        }
                    }

                    //写入消息
                    if (order.getType()==2){//课程
                        BasicsMessageTemplate basicsMessageTemplate = basicsMessageTemplateMapper.selectById(4);
                        if (basicsMessageTemplate!=null){
                            User user = userMapper.selectById(order.getUserId());
                            String wechatName = user.getWechatName();
                            String zfsj = DateTimeUtil.getStrDateTime(order.getZfsjTime());

                            UserMessage userMessage=new UserMessage();
                            userMessage.setUserId(order.getUserId());
                            userMessage.setGlId(order.getId());
                            userMessage.setType(1);
                            userMessage.setFsdx(-1);
                            userMessage.setName(basicsMessageTemplate.getName());
                            String detail=basicsMessageTemplate.getDetail().replace("{name}",wechatName);
                            detail=detail.replace("{time}",zfsj);
                            detail=detail.replace("{coursename}",spmc);
                            userMessage.setDetail(detail);
                            userMessageMapper.insert(userMessage);
                        }
                    }else if (order.getType()==3 || order.getType()==4 || order.getType()==5){
                        BasicsMessageTemplate basicsMessageTemplate = basicsMessageTemplateMapper.selectById(7);
                        if (basicsMessageTemplate!=null){
                            User user = userMapper.selectById(order.getUserId());
                            String wechatName = user.getWechatName();
                            String zfsj = DateTimeUtil.getStrDateTime(order.getZfsjTime());

                            UserMessage userMessage=new UserMessage();
                            userMessage.setUserId(order.getUserId());
                            userMessage.setGlId(order.getId());
                            userMessage.setType(1);
                            userMessage.setFsdx(-1);
                            userMessage.setName(basicsMessageTemplate.getName());
                            String detail=basicsMessageTemplate.getDetail().replace("{name}",wechatName).replace("{time}",zfsj).replace("{commodity}",spmc);
                            userMessage.setDetail(detail);
                            userMessageMapper.insert(userMessage);
                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }


}
