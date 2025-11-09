package com.yq.ms.service.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.generator.IFill;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderDetails;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.basics.UserAddressMapper;
import com.yq.ms.mapper.commodity.CommodityInformationMapper;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterClassroomCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.order.OrderDetailsMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.service.wx.WxService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.OrderNoUtil;
import com.yq.ms.utils.wx.*;
import com.yq.ms.vo.OrderDetailsVo;
import com.yq.ms.vo.OrderPageVo;
import com.yq.ms.vo.OrderVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户订单信息冗余表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Service
@Transactional
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Value("${notify.url}")
    private String url;
    @Resource
    OrderMapper orderMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;


    @Resource
    UserAddressMapper userAddressMapper;
    @Resource
    CommodityInformationMapper commodityInformationMapper;
    @Resource
    OrderDetailsMapper orderDetailsMapper;
    @Resource
    CommoditySpecificationsMapper commoditySpecificationsMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    WxService wxService;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;

    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMpper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;

    @Override
    public OrderDto getSp(OrderPageVo orderPageVo) {
        OrderDto sp = orderMapper.getSpHt(orderPageVo.getId());
        return sp;
    }

    @Override
    public void xxsh(Order order) {
        Order o = orderMapper.selectById(order);
        Long teacherId = UserThreadLocal.get().getTeacherId();
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherId);
        if (o.getOrganizationId().compareTo(teacherInformation.getOrganizationId())!=0){
            throw new MyException("核销失败：只能核销本阵地的订单");
        }
        o.setSfwc(1);
        o.setOrderState(2);
        o.setShsjTime(new Date());
        o.setUserXxhxId(UserThreadLocal.get().getTeacherId());
        orderMapper.updateById(o);
    }


    @Override
    public IPage<OrderDto> pageSpUser(OrderPageVo orderPageVo) {
        IPage<OrderDto> iPage=new Page<>(orderPageVo.getPage(),orderPageVo.getSize());
        orderPageVo.setYhkj(0);
        //0-待付款，1-待收货  2-已完成  99-已失效
        if (orderPageVo.getState()!=null && orderPageVo.getState()==99){
            orderPageVo.setState(null);
            orderPageVo.setSxsjTime(new Date());
            orderPageVo.setPayState(0);
        }
        if (orderPageVo.getState()!=null && orderPageVo.getState()==0){
            orderPageVo.setState(null);
            orderPageVo.setPayState(0);
        }

        if (orderPageVo.getState()!=null && orderPageVo.getState()==1){
            orderPageVo.setState(null);
            orderPageVo.setPayState(1);
            orderPageVo.setSfwc(0);
        }
        if (orderPageVo.getState()!=null && orderPageVo.getState()==2){
            orderPageVo.setState(null);
            orderPageVo.setPayState(1);
            orderPageVo.setSfwc(1);
        }
        orderPageVo.setUserId(null);
        if (orderPageVo.getYear()!=null && !orderPageVo.getYear().equals("") && orderPageVo.getMonth()!=null && !orderPageVo.getMonth().equals("")){
            orderPageVo.setKssj(orderPageVo.getYear()+"-"+orderPageVo.getMonth()+"-01 00:00:00");
            if (orderPageVo.getMonth()==12){
                orderPageVo.setYear(orderPageVo.getYear()+1);
                orderPageVo.setMonth(1);
            }
            orderPageVo.setJssj(orderPageVo.getYear()+"-"+orderPageVo.getMonth()+"-01 00:00:00");

        }
        Long teacherId = UserThreadLocal.get().getTeacherId();
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherId);
        if (teacherInformation!=null){
            orderPageVo.setOrganizationId(teacherInformation.getOrganizationId());
        }
        orderPageVo.setZcsp(1);
        orderMapper.pageSpUser(iPage,orderPageVo);
        return iPage;
    }


    @Override
    public Map<String,Object> add(OrderVo orderVo) {
        Order order=new Order();
        Map<String,Object> map=new HashMap<>();
        User user = UserThreadLocal.get();
        Long userId = user.getId();
        order.setUserId(userId);
        BigDecimal originalPrice=new BigDecimal(0);//原价
        BigDecimal currentPrice=new BigDecimal(0);//实际金额
        BigDecimal postageMoney=new BigDecimal(0);//邮费
        Long organizationId=null;
        String orderNumber= CommonUtil.generateOrderId();//订单号

        UserAddress address = userAddressMapper.selectById(orderVo.getUserAddressId());


        order.setZdjsId(orderVo.getZdjsId());
        order.setPayState(0);
        order.setPayType(orderVo.getPayType());
        order.setOrderState(0);
        order.setIsRefund(0);
        order.setRefundPrice(new BigDecimal(0));
        order.setType(orderVo.getType());
        order.setOrderCode(orderNumber);
        order.setSfwc(0);
        if (address!=null){
            order.setConsigneeName(address.getName());
            order.setConsigneePhone(address.getPhone());
            order.setConsigneeAddress(address.getAddress());
            order.setConsigneeHouseNumber(address.getHouseNumber());
        }
        order.setRemarks(orderVo.getRemarks());
        order.setYhkj(0);
        Date dateAfter = DateTimeUtil.getDateAfter(new Date(), 1);
        order.setSxsjTime(dateAfter);
        if (address!=null){
            order.setConsigneeName(address.getName());
            order.setConsigneePhone(address.getPhone());
            order.setConsigneeAddress(address.getAddress());
            order.setConsigneeHouseNumber(address.getHouseNumber());
        }
        List<OrderDetailsVo> list = orderVo.getList();
        for (int i = 0; i < list.size(); i++) {
            Long orderId = OrderNoUtil.generateOrderNoNumber();
            order.setId(orderId);
            OrderDetailsVo orderDetailsVo = list.get(i);
            OrderDetails orderDetails=new OrderDetails();
            orderDetails.setOrderId(orderId);
            orderDetails.setStudentId(orderDetailsVo.getStudentId());
            orderDetails.setGlId(orderDetailsVo.getId());
            orderDetails.setSpecificationsId(orderDetailsVo.getSpecificationsId());
            orderDetails.setNumber(orderDetailsVo.getNumber());

            if ( orderVo.getType()==3 || orderVo.getType()==4 || orderVo.getType()==5){
                CommodityInformation information = commodityInformationMapper.selectById(orderDetailsVo.getId());
                organizationId=information.getOrganizationId();

                if(orderVo.getType()==3 || orderVo.getType()==4 ){
                    CommoditySpecifications commoditySpecifications = commoditySpecificationsMapper.selectById(orderDetailsVo.getSpecificationsId());
                    if (orderVo.getType()==4){
                        if (commoditySpecifications.getNumber().compareTo(orderDetailsVo.getNumber())==-1){
                            throw new MyException("库存不足");
                        }
                        commoditySpecifications.setNumber(commoditySpecifications.getNumber()-orderDetailsVo.getNumber());
                        commoditySpecifications.setNumberFreeze(commoditySpecifications.getNumberFreeze()-orderDetailsVo.getNumber());
                        commoditySpecificationsMapper.updateById(commoditySpecifications);
                    }
                    orderDetails.setOriginalPrice(commoditySpecifications.getOriginalPrice());
                    orderDetails.setCurrentPrice(commoditySpecifications.getCurrentPrice());
                }else {
                    orderDetails.setOriginalPrice(information.getOriginalPrice());
                    orderDetails.setCurrentPrice(information.getCurrentPrice());
                    orderDetails.setYxts(information.getYxts());
                }

                orderDetails.setPostageMoney(information.getYf());
                orderDetails.setYjfs(information.getYjfs());
                orderDetails.setLqdz(information.getLqdz());
                orderDetails.setThansz(information.getThansz());


            }else if (orderVo.getType()==2){

//                JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(orderDetailsVo.getId());
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(orderDetailsVo.getId());
                JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());


                QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
                queryWrapper.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
                queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
                queryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
                queryWrapper.eq("state",1);
                Long aLong = jwSemesterCourseUserMapper.selectCount(queryWrapper);
                if (aLong.intValue()>=course.getYjzs()){
                    throw new MyException("报名人数已满");
                }

                queryWrapper.eq("student_id",orderDetailsVo.getStudentId());
                boolean exists = jwSemesterCourseUserMapper.exists(queryWrapper);
                if (exists){
                    throw new MyException("请不要重复报名");
                }


                orderDetails.setOriginalPrice(course.getFy());
                orderDetails.setCurrentPrice(course.getFy());
                orderDetailsVo.setNumber(1);
                orderDetails.setNumber(1);
                orderDetails.setPostageMoney(new BigDecimal(0));
                organizationId=jwSemesterClassroomCourse.getOrganizationId();
            } else {
                throw new MyException("商品信息错误");
            }

            orderDetails.setRefundPrice(new BigDecimal(0));

            originalPrice=originalPrice.add(orderDetails.getOriginalPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            currentPrice=currentPrice.add(orderDetails.getCurrentPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            postageMoney=postageMoney.add(orderDetails.getPostageMoney());
            orderDetailsMapper.insert(orderDetails);

            order.setOriginalPrice(orderDetails.getOriginalPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            order.setCurrentPrice(orderDetails.getCurrentPrice().multiply(new BigDecimal(orderDetailsVo.getNumber())));
            order.setPostageMoney(orderDetails.getPostageMoney());
            order.setOrganizationId(organizationId);
            order.setSqshz(0);
            order.setPayCash(orderDetails.getCurrentPrice().multiply(new BigDecimal(orderDetails.getNumber())).add(orderDetails.getPostageMoney()));
            orderMapper.insert(order);
            if (orderVo.getType()==2){
                JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(orderDetailsVo.getId());
//                JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(orderDetails.getGlId());
                JwSemesterCourseUser jwSemesterCourseUser=new JwSemesterCourseUser();
                jwSemesterCourseUser.setSemesterId(jwSemesterClassroomCourse.getSemesterId());
                jwSemesterCourseUser.setOrganizationId(jwSemesterClassroomCourse.getOrganizationId());
                jwSemesterCourseUser.setCourseId(jwSemesterClassroomCourse.getCourseId());
                jwSemesterCourseUser.setUserId(order.getUserId());
                jwSemesterCourseUser.setStudentId(orderDetails.getStudentId());
                jwSemesterCourseUser.setState(0);
                jwSemesterCourseUser.setOrderId(order.getId());
                jwSemesterCourseUserMpper.insert(jwSemesterCourseUser);
            }
        }

        if (currentPrice.compareTo(new BigDecimal(0))<1){
            //免费
            wxService.zfcgcz(orderNumber,9);
            map.put("orderId",order.getId());
            map.put("time", DateTimeUtil.getStrDateTime(new Date()));
            map.put("zfzt",1);
            return map;
        }

        String fee=currentPrice.multiply(new BigDecimal(100)).intValue()+"";
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(-1l);//organizationId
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
            data.put("notify_url", url + "/wx/callback");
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


                    map.put("orderId",order.getId());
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
    public IPage<OrderDto> pageSp(OrderPageVo orderPageVo) {
        IPage<OrderDto> iPage=new Page<>(orderPageVo.getPage(),orderPageVo.getSize());
        orderPageVo.setYhkj(0);
        //0-待付款，1-待收货  2-已完成  99-已失效
        if (orderPageVo.getState()!=null && orderPageVo.getState()==99){
            orderPageVo.setState(null);
            orderPageVo.setSxsjTime(new Date());
            orderPageVo.setPayState(0);
        }
        if (orderPageVo.getState()!=null && orderPageVo.getState()==0){
            orderPageVo.setState(null);
            orderPageVo.setPayState(0);
        }

        if (orderPageVo.getState()!=null && orderPageVo.getState()==1){
            orderPageVo.setState(null);
            orderPageVo.setPayState(1);
            orderPageVo.setSfwc(0);
        }
        if (orderPageVo.getState()!=null && orderPageVo.getState()==2){
            orderPageVo.setState(null);
            orderPageVo.setPayState(1);
            orderPageVo.setSfwc(1);
        }
        orderPageVo.setUserId(UserThreadLocal.get().getId());
        orderMapper.pageSp(iPage,orderPageVo);
        return iPage;
    }


    @Override
    public void qxdd(Long orderId) {
        orderMapper.deleteById(orderId);
    }

    @Override
    public Map<String, Object> hqzfxx(Long orderId) {
        User user = UserThreadLocal.get();
        Order order = orderMapper.selectById(orderId);
        if (order.getPayState()==1){
            throw new MyException("订单已支付");
        }
        if (order.getType()==2){
            QueryWrapper<OrderDetails> queryWrapper44=new QueryWrapper<>();
            queryWrapper44.eq("order_id",order.getId());
            OrderDetails orderDetails = orderDetailsMapper.selectOne(queryWrapper44);
            JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(orderDetails.getGlId());
            JwCourse course = jwCourseMapper.selectById(jwSemesterClassroomCourse.getCourseId());

            QueryWrapper<JwSemesterCourseUser> queryWrapper33=new QueryWrapper<>();
            queryWrapper33.eq("order_id",order.getId());
            JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectOne(queryWrapper33);

            QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("semester_id",jwSemesterCourseUser.getSemesterId());
            queryWrapper.eq("organization_id",jwSemesterCourseUser.getOrganizationId());
            queryWrapper.eq("course_id",jwSemesterCourseUser.getCourseId());
            queryWrapper.eq("state",1);
            Long aLong = jwSemesterCourseUserMapper.selectCount(queryWrapper);
            if (aLong.intValue()>=course.getYjzs()){
                throw new MyException("报名人数已满");
            }

            queryWrapper.eq("student_id",orderDetails.getStudentId());
            boolean exists = jwSemesterCourseUserMapper.exists(queryWrapper);
            if (exists){
                throw new MyException("请不要重复报名");
            }
        }
        String orderNumber= CommonUtil.generateOrderId();//订单号
        order.setOrderCode(orderNumber);
        orderMapper.updateById(order);
        Map<String, Object> map=new HashMap<>();
        String fee=order.getCurrentPrice().multiply(new BigDecimal(100)).intValue()+"";
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(order.getOrganizationId());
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
            data.put("notify_url", url + "/wx/callback");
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


                    map.put("orderId",order.getId());
                    map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new MyException("生成微信支付订单失败");
        }

        return map;
    }

    @Override
    public OrderDto cxzfzt(OrderPageVo orderPageVo) {
        OrderDto spByOrderCode = orderMapper.getSp(orderPageVo.getId());
        return spByOrderCode;
    }

    @Override
    public void ddqrsh(Long id) {
        Order order = orderMapper.selectById(id);
        order.setShsjTime(new Date());
        order.setSfwc(1);
        order.setOrderState(2);
        orderMapper.updateById(order);
    }

    @Override
    public void qxdd(Order order) {
        Order order1 = orderMapper.selectById(order.getId());
        if (order1.getPayState()==1){
            throw new MyException("订单已支付,不能取消");
        }

        orderMapper.deleteById(order1.getId());
    }
}
