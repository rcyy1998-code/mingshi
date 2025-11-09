package com.yq.ms.service.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.OrderDaochuDto;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderDetails;
import com.yq.ms.entity.order.OrderNegotiationRecord;
import com.yq.ms.entity.order.OrderRefundRequest;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.vo.UserVo;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.commodity.CommodityInformationMapper;
import com.yq.ms.mapper.commodity.CommodityTypeMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.jw.JwSpecialityMapper;
import com.yq.ms.mapper.order.OrderDetailsMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.order.OrderNegotiationRecordMapper;
import com.yq.ms.mapper.order.OrderRefundRequestMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.ExcelUtil;
import com.yq.ms.utils.wx.CommonUtil;
import com.yq.ms.utils.wx.MyWXPayConfig;
import com.yq.ms.utils.wx.WXPay;
import com.yq.ms.utils.wx.WXPayUtil;
import com.yq.ms.vo.OrderPageVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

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
    OrderRefundRequestMapper orderRefundRequestMapper;
    @Resource
    OrderNegotiationRecordMapper orderNegotiationRecordMapper;

    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;

    @Resource
    OrderDetailsMapper orderDetailsMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMpper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    CommodityInformationMapper commodityInformationMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Resource
    CommodityTypeMapper commodityTypeMapper;
    public IPage<OrderDto> pageSp(OrderPageVo orderPageVo) {
        IPage<OrderDto> iPage=new Page<>(orderPageVo.getPage(),orderPageVo.getSize());
        iPage = orderMapper.pageSpHt(iPage,orderPageVo);
        for (int i = 0;i<iPage.getRecords().size();i++){
            List<OrderDetails> details = orderDetailsMapper.selectList(new QueryWrapper<OrderDetails>().eq("order_id", iPage.getRecords().get(i).getId()));
            CommodityInformation byId = commodityInformationMapper.selectById(details.get(0).getGlId());
            if (Objects.isNull(byId))
                continue;
            if (!Objects.isNull(byId.getDlId())){
                JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(byId.getDlId());
                iPage.getRecords().get(i).setDlName(jwSpeciality.getName());
                JwSpeciality jwSpeciality1 = jwSpecialityMapper.selectById(byId.getZyId());
                iPage.getRecords().get(i).setZyName(jwSpeciality1.getName());
            }else {
                CommodityType commodityType = commodityTypeMapper.selectById(iPage.getRecords().get(i).getTypeId());
                JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(commodityType.getDlId());
                iPage.getRecords().get(i).setDlName(jwSpeciality.getName());
                JwSpeciality jwSpeciality1 = jwSpecialityMapper.selectById(commodityType.getZyId());
                iPage.getRecords().get(i).setZyName(jwSpeciality1.getName());
            }
        }
        return iPage;
    }

    @Override
    public void pageSpDaochu(OrderPageVo orderPageVo) {

        IPage<OrderDto> iPage=new Page<>(orderPageVo.getPage(),1000);
        orderMapper.pageSpHt(iPage,orderPageVo);
        List<OrderDto> records = iPage.getRecords();
        List<OrderDaochuDto> list=new ArrayList<>();
        for (int i = 0; i < records.size(); i++) {
            OrderDto orderDto = records.get(i);
            OrderDaochuDto dto=new OrderDaochuDto();
            dto.setId(orderDto.getId()+" ");
            dto.setTypeName(orderDto.getTypeName());
            dto.setSpfl(orderDto.getSpfl());
            dto.setName(orderDto.getName());
            dto.setPayCash(orderDto.getPayCash());
            dto.setSpecificationsName(orderDto.getSpecificationsName());
            dto.setUserName(orderDto.getUserName());
            dto.setStudentName(orderDto.getStudentName());
            dto.setUserPhone(orderDto.getUserPhone());
            dto.setZfsjTime(DateTimeUtil.getStrDateTime(orderDto.getZfsjTime()));
            if (orderDto.getOrderState()!=null){
                if (orderDto.getOrderState()==0){
                    dto.setOrderState("未支付");
                }else {
                    dto.setOrderState("已支付");
                }
            }
            list.add(dto);
        }
        try{
            ExcelUtil.doWrite("购买记录","购买记录",OrderDaochuDto.class,list);
        }catch (Exception e){

        }

    }

    @Override
    public OrderDto getSp(OrderPageVo orderPageVo) {
        OrderDto sp = orderMapper.getSpHt(orderPageVo.getId());
        return sp;
    }

    @Override
    public void txydh(Order order) {
        Order o = orderMapper.selectById(order.getId());
//        if (o.getOrderState()!=0){
//            throw new MyException("操作失败:状态错误");
//        }
        o.setWlName(order.getWlName());
        o.setWlNumber(order.getWlNumber());
        o.setOrderState(1);
        orderMapper.updateById(o);
    }

    @Override
    public void qrsh(Order order) {
        Order o = orderMapper.selectById(order.getId());
//        if (o.getOrderState()!=31 && o.getOrderState()!=32 ){
//            throw new MyException("操作失败:状态错误");
//        }
        o.setOrderState(order.getOrderState());
        orderMapper.updateById(o);

        OrderNegotiationRecord orderNegotiationRecord=new OrderNegotiationRecord();
        if (o.getOrderState()==31 ){
            orderNegotiationRecord.setTitle("平台确认收货");

//
//            if(order.getTkfs()==1){
//                tuikuan(o);
//            }else{
//                QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
//                queryWrapper.eq("order_id",o.getId());
//                OrderRefundRequest refundRequest = orderRefundRequestMapper.selectOne(queryWrapper);
//                refundRequest.setTkfs(2);
//                orderRefundRequestMapper.updateById(refundRequest);
//            }


        }else{
            orderNegotiationRecord.setTitle("平台确认收货");
            orderNegotiationRecord.setDetails("平台已确认收货,将尽快为您发货");
        }
        orderNegotiationRecord.setType(1);
        orderNegotiationRecord.setOrderId(o.getId());
        orderNegotiationRecordMapper.insert(orderNegotiationRecord);
    }
    @Override
    public void qrsh1(Order order) {

        Order o = orderMapper.selectById(order.getId());
        o.setOrderState(order.getOrderState());
        orderMapper.updateById(o);
        if(order.getTkfs()==1){
            tuikuan(o);
        }else{
            QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("order_id",o.getId());
            OrderRefundRequest refundRequest = orderRefundRequestMapper.selectOne(queryWrapper);
            refundRequest.setTkfs(2);
            refundRequest.setTkrId(UserThreadLocal.get().getId());
            orderRefundRequestMapper.updateById(refundRequest);
        }
    }

    @Override
    public void zcfh(Order order) {
        Order o = orderMapper.selectById(order.getId());
//        if (o.getOrderState()!=42){
//            throw new MyException("操作失败:状态错误");
//        }
        o.setOrderState(52);
        orderMapper.updateById(o);

        QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id",o.getId());
        OrderRefundRequest orderRefundRequest = orderRefundRequestMapper.selectOne(queryWrapper);
        orderRefundRequest.setPtWlNumber(order.getWlNumber());
        orderRefundRequest.setPtWlName(order.getWlName());
        orderRefundRequestMapper.updateById(orderRefundRequest);

        OrderNegotiationRecord orderNegotiationRecord=new OrderNegotiationRecord();
        orderNegotiationRecord.setTitle("平台发货");
        orderNegotiationRecord.setDetails("平台已发货，请注意查收");
        orderNegotiationRecord.setType(1);
        orderNegotiationRecord.setOrderId(o.getId());
        orderNegotiationRecordMapper.insert(orderNegotiationRecord);
    }

    @Override
    public void tuikuan(Order o) {
        //立即退款
        String orderRefundNumber= CommonUtil.generateOrderId();//订单号
        QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id",o.getId());
        OrderRefundRequest orderRefundRequest = orderRefundRequestMapper.selectOne(queryWrapper);
        orderRefundRequest.setOrderRefundNumber(orderRefundNumber);
        orderRefundRequest.setTksjTime(new Date());
        orderRefundRequest.setTkfs(1);
        orderRefundRequest.setTkrId(UserThreadLocal.get().getId());
        orderRefundRequestMapper.updateById(orderRefundRequest);

        String fee=o.getCurrentPrice().multiply(new BigDecimal(100)).toBigInteger().toString();
        String yy="";
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(o.getOrganizationId());
            MyWXPayConfig wxPayConfig = new MyWXPayConfig();
            wxPayConfig.setAppID(organizationPayConfig.getAppId());
            wxPayConfig.setKey(organizationPayConfig.getKeyId());
            wxPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(wxPayConfig);
            Map<String, String> data = new HashMap<>();
            String nonceStr = WXPayUtil.generateNonceStr();
            //随机字符串
            data.put("nonce_str", nonceStr);
            //商户订单号
            data.put("out_trade_no", o.getOrderCode());
            //商户退款单号
            data.put("out_refund_no", orderRefundNumber);
            //订单金额
            data.put("total_fee", fee);
            //退款金额
            data.put("refund_fee", fee);
            //退款结果通知url
            data.put("notify_url", url + "/api/wx/callback/refund");
            Map<String, String> result = wxPay.refund(data);
            if (result != null) {
                String returnMsg = result.get("return_msg");
                String returnCode = result.get("return_code");
                if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                    String resultCode = result.get("result_code");
                    if ("SUCCESS".equals(resultCode)) {
                        return;
                    }
                    String errCodeDes = result.get("err_code_des");
                    log.error("退款申请失败->" + errCodeDes);

                } else {
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                    log.error("退款申请失败->" + returnMsg);
                }
            }
        }catch (Exception e){

        }
    }

    @Override
    public void jfspqrsh(Order order) {
        Order order1 = orderMapper.selectById(order.getId());
        order1.setOrderState(2);
        orderMapper.updateById(order1);
    }

    @Override
    public void xxqrzf(Order o) {
        Order order = orderMapper.selectById(o.getId());
        order.setPayState(1);
        order.setOrderState(2);
        order.setPayType(3);
        order.setXxzfqrrUserId(UserThreadLocal.get().getId());

        orderMapper.updateById(order);
        QueryWrapper<OrderDetails> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("order_id",order.getId());
        List<OrderDetails> orderDetails = orderDetailsMapper.selectList(queryWrapper1);

        for (int i = 0; i < orderDetails.size(); i++) {
            QueryWrapper<JwSemesterCourseUser> queryWrapper2=new QueryWrapper<>();
            queryWrapper2.eq("order_id",order.getId());
            JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMpper.selectOne(queryWrapper2);
            jwSemesterCourseUser.setState(1);
            jwSemesterCourseUserMpper.updateById(jwSemesterCourseUser);

        }
    }

    @Override
    public Order get(Long id) {
        Order order = orderMapper.selectById(id);
        return order;
    }

    @Override
    public Map<String, Object> cxhxjl(Long id) {
        Order order = orderMapper.selectById(id);
        Map<String, Object> map=new HashMap<>();
        map.put("hxsj",DateTimeUtil.getStrDateTime(order.getShsjTime()));
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(order.getUserXxhxId());
        if (teacherInformation!=null){
            map.put("hxr",teacherInformation.getName());
        }


        return map;
    }

    @Override
    public Long spsum(UserVo vo) {
        Long s1 = orderMapper.spsum(vo);
        return s1;
    }

    @Override
    public Double spsum1(UserVo vo) {
        Double s1 = orderMapper.spsum1(vo);
        return s1;
    }

}
