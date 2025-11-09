package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseKctkXq;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.StudentExtend;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseKctkMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseKctkXqMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.student.StudentExtendMapper;
import com.yq.ms.service.jw.JwSemesterCourseKctkXqService;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.wx.*;
import com.yq.ms.vo.JwSemesterCourseKctkXqVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程-课程退课_详情 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Service
@Transactional
public class JwSemesterCourseKctkXqServiceImpl extends ServiceImpl<JwSemesterCourseKctkXqMapper, JwSemesterCourseKctkXq> implements JwSemesterCourseKctkXqService {

    @Resource
    JwSemesterCourseKctkXqMapper jwSemesterCourseKctkXqMapper;
    @Resource
    JwSemesterCourseKctkMapper jwSemesterCourseKctkMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    OrderService orderService;
    @Resource
    OrderMapper orderMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;

    @Resource
    StudentExtendMapper studentExtendMapper;

    @Value("${notify.url}")
    private String url;
    @Override
    public IPage<JwSemesterCourseKctkXq> page(JwSemesterCourseKctkXqVo vo) {

        vo.setUserId(UserThreadLocal.get().getId());

        IPage<JwSemesterCourseKctkXq> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseKctkXqMapper.page(iPage,vo);
        return iPage;
    }

    @Override
    public Map<String, Object> cxzfxx(Long id) {
        User user = UserThreadLocal.get();
        JwSemesterCourseKctkXq jwSemesterCourseKctkXq = jwSemesterCourseKctkXqMapper.selectById(id);

        String orderNumber= CommonUtil.generateOrderId();//订单号
        jwSemesterCourseKctkXq.setOrderCode(orderNumber);
        jwSemesterCourseKctkXqMapper.updateById(jwSemesterCourseKctkXq);
        Map<String,Object> map=new HashMap<>();
        String fee=jwSemesterCourseKctkXq.getJe().multiply(new BigDecimal(100)).intValue()+"";
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(jwSemesterCourseKctkXq.getOrganizationId());
            MyWXPayConfig wxPayConfig = new MyWXPayConfig();
            wxPayConfig.setAppID(organizationPayConfig.getAppId());
            wxPayConfig.setKey(organizationPayConfig.getKeyId());
            wxPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(wxPayConfig);
            Map<String, String> data = new HashMap<>();
            data.put("body", "购买商品");
            data.put("out_trade_no", orderNumber);
            String nonceStr = WXPayUtil.generateNonceStr();
            data.put("nonce_str", nonceStr);
            data.put("fee_type", "CNY");
            String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
//            data.put("time_expire",format);
            data.put("openid", user.getOpenId());
            data.put("total_fee", fee);
            data.put("spbill_create_ip", "127.0.0.1");
            data.put("trade_type", "JSAPI");
            data.put("notify_url", url + "/wx/callback/bjfy");
            Map<String, String> result = wxPay.unifiedOrder(data);
            if (result != null) {
                String returnMsg = result.get("return_msg");
                String returnCode = result.get("return_code");
                if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {

                    Map<String, String> resultMap = new HashMap<>();
                    resultMap.put("appId", result.get("appid"));
                    resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
                    resultMap.put("nonceStr", nonceStr);
                    resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
                    SignType signType = SignType.MD5;
                    resultMap.put("signType", signType.name());
                    String signature = null;
                    signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);

                    resultMap.put("paySign", signature);
                    resultMap.put("orderId", orderNumber);
                    map.put("payMessage",resultMap);


                    map.put("orderId",jwSemesterCourseKctkXq.getId());
                    map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                    map.put("zfzt",0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new MyException("生成微信支付订单失败");
        }

        return map;
    }

    @Override
    public JwSemesterCourseKctkXq cxzfzt(JwSemesterCourseKctkXqVo vo) {
        QueryWrapper<JwSemesterCourseKctkXq> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_code",vo.getOrderNumber());
        JwSemesterCourseKctkXq jwSemesterCourseKctkXq = jwSemesterCourseKctkXqMapper.selectOne(queryWrapper);
        return jwSemesterCourseKctkXq;
    }


}
