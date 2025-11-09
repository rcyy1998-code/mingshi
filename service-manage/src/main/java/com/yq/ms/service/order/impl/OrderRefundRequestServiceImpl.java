package com.yq.ms.service.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderNegotiationRecord;
import com.yq.ms.entity.order.OrderRefundRequest;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.order.OrderNegotiationRecordMapper;
import com.yq.ms.mapper.order.OrderRefundRequestMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.service.order.OrderRefundRequestService;
import com.yq.ms.service.order.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;

/**
 * <p>
 * 订单-退款申请 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Service
@Transactional
public class OrderRefundRequestServiceImpl extends ServiceImpl<OrderRefundRequestMapper, OrderRefundRequest> implements OrderRefundRequestService {

    @Resource
    OrderRefundRequestMapper orderRefundRequestMapper;
    @Resource
    OrderNegotiationRecordMapper orderNegotiationRecordMapper;
    @Resource
    OrderMapper orderMapper;
    @Resource
    OrderService orderService;
    @Resource
    UserMapper userMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;

    @Override
    public void audit(OrderRefundRequest orderRefundRequest) {
        if (orderRefundRequest.getId()!=null){
            orderRefundRequest.setOrderId(orderRefundRequest.getId());
        }

        Order o = orderMapper.selectById(orderRefundRequest.getOrderId());
        if (o.getOrderState()!=11 && o.getOrderState()!=12 && o.getOrderState()!=13){
            throw new MyException("操作失败:状态错误");
        }

        o.setOrderState(orderRefundRequest.getOrderState());
        o.setRefundPrice(orderRefundRequest.getRefundPrice());
        orderMapper.updateById(o);

        QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id",orderRefundRequest.getOrderId());
        queryWrapper.eq("audit_state",0);
        OrderRefundRequest refundRequest = orderRefundRequestMapper.selectOne(queryWrapper);
        refundRequest.setAuditTime(new Date());
        refundRequest.setAuditState(orderRefundRequest.getAuditState());
        refundRequest.setAuditExplain(orderRefundRequest.getAuditExplain());
        refundRequest.setAuditUserId(UserThreadLocal.get().getId());
        refundRequest.setTkfs(orderRefundRequest.getTkfs());
        refundRequest.setTksjTime(new Date());
        orderRefundRequestMapper.updateById(refundRequest);

        OrderNegotiationRecord orderNegotiationRecord=new OrderNegotiationRecord();

        if (refundRequest.getType()==1){
            if (orderRefundRequest.getAuditState()==1){//审核通过
                orderNegotiationRecord.setTitle("审核同意");
                orderNegotiationRecord.setDetails("审核通过,已退款");
                orderNegotiationRecord.setType(1);
                if (orderRefundRequest.getTkfs()==1){
                    orderService.tuikuan(o);
                }
            }else{
                orderNegotiationRecord.setTitle("审核拒绝");
                orderNegotiationRecord.setDetails(orderRefundRequest.getAuditExplain());
                orderNegotiationRecord.setType(1);
            }
            orderNegotiationRecord.setOrderId(orderRefundRequest.getOrderId());
            orderNegotiationRecordMapper.insert(orderNegotiationRecord);
        }else if (refundRequest.getType()==2){
            if (orderRefundRequest.getAuditState()==1){//审核通过
                orderNegotiationRecord.setTitle("审核同意");
                orderNegotiationRecord.setDetails("请尽快发货，并上传运单号");
                orderNegotiationRecord.setType(1);

            }else{
                orderNegotiationRecord.setTitle("审核拒绝");
                orderNegotiationRecord.setDetails(orderRefundRequest.getAuditExplain());
                orderNegotiationRecord.setType(1);
            }
            orderNegotiationRecord.setOrderId(orderRefundRequest.getOrderId());
            orderNegotiationRecordMapper.insert(orderNegotiationRecord);
        }else {
            if (orderRefundRequest.getAuditState()==1){//审核通过
                if (orderRefundRequest.getTkfs()==1){
                    orderService.tuikuan(o);
                }
            }else{

            }

        }

    }

    @Override
    public void add(OrderRefundRequest orderRefundRequest) {
        /**
         * 类型：	1-赛事	2-课程	3-考级商品	4-教辅商品	5-其他商品
         */
//        private Integer type;
        Order order = orderMapper.selectById(orderRefundRequest.getOrderId());
//        if (order.getOrderState()!=2){
//            throw new MyException("操作失败:状态错误");
//        }

        order.setSqshz(1);
        order.setShType(3);
        order.setOrderState(13);
        order.setRefundPrice(orderRefundRequest.getRefundPrice());
        orderRefundRequest.setType(3);

        orderMapper.updateById(order);
        orderRefundRequest.setAuditState(1);
        orderRefundRequest.setAuditUserId(UserThreadLocal.get().getId());
        orderRefundRequest.setTksjTime(new Date());
        orderRefundRequestMapper.insert(orderRefundRequest);

        OrderNegotiationRecord orderNegotiationRecord=new OrderNegotiationRecord();
        orderNegotiationRecord.setTitle("买家发起了仅退款申请");
        orderNegotiationRecord.setOrderId(orderRefundRequest.getOrderId());
        orderNegotiationRecord.setDetails(orderRefundRequest.getDetails());
        orderNegotiationRecord.setImgs(orderRefundRequest.getImgs());
        orderNegotiationRecord.setType(1);
        orderNegotiationRecord.setOrderId(order.getId());
        orderNegotiationRecordMapper.insert(orderNegotiationRecord);
        OrderNegotiationRecord orderNegotiationRecord1=new OrderNegotiationRecord();
        orderNegotiationRecord1.setTitle("等待审核");
        orderNegotiationRecord1.setDetails("您提交的服务单正在审核中");
        orderNegotiationRecord1.setType(0);
        orderNegotiationRecord1.setOrderId(order.getId());
        orderNegotiationRecordMapper.insert(orderNegotiationRecord1);

        if (orderRefundRequest.getTkfs()==1){
            orderService.tuikuan(order);
        }

        QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id", order.getId());
        JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectOne(queryWrapper);
        jwSemesterCourseUser.setTkzt(1);
        jwSemesterCourseUserMapper.updateById(jwSemesterCourseUser);
    }

    @Override
    public OrderRefundRequest cdshly(Long orderId) {
        OrderRefundRequest cdshly = orderRefundRequestMapper.cdshly(orderId);
        if (cdshly==null){
            cdshly=new OrderRefundRequest();
        }
        User user = userMapper.selectById(cdshly.getAuditUserId());
        if (user!=null){
            cdshly.setAuditUserName(user.getNickname());
        }
        Order order = orderMapper.selectById(orderId);

        cdshly.setRefundPrice(order.getRefundPrice());
        User user1 = userMapper.selectById(order.getUserId());
        if (user1!=null){
            cdshly.setFqrName(user1.getWechatName());
        }
        return cdshly;
    }
}
