package com.yq.ms.service.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderNegotiationRecord;
import com.yq.ms.entity.order.OrderRefundRequest;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.order.OrderNegotiationRecordMapper;
import com.yq.ms.mapper.order.OrderRefundRequestMapper;
import com.yq.ms.service.order.OrderRefundRequestService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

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
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;

    @Override
    public void add(OrderRefundRequest orderRefundRequest) {
        /**
         * 类型：	1-赛事	2-课程	3-考级商品	4-教辅商品	5-其他商品
         */
//        private Integer type;
        Order order = orderMapper.selectById(orderRefundRequest.getOrderId());
        if (order.getOrderState()!=2){
            if (order.getOrderState()==91 || order.getOrderState()==92 || order.getOrderState()==93){
                orderRefundRequestMapper.deleteByOrderId(order.getId());
                orderNegotiationRecordMapper.deleteByOrderId(order.getId());
            }else {
//                throw new MyException("操作失败:状态错误");
            }

        }else {
            orderRefundRequestMapper.deleteByOrderId(order.getId());
            orderNegotiationRecordMapper.deleteByOrderId(order.getId());
        }

        order.setSqshz(1);
        order.setShType(orderRefundRequest.getType());
        if (order.getType()==4){
            if (orderRefundRequest.getType()==1){
                order.setOrderState(11);
            }else {
                orderRefundRequest.setType(2);
                order.setOrderState(12);
            }

        }else {
            order.setOrderState(13);
            orderRefundRequest.setType(3);
        }

        orderMapper.updateById(order);
        orderRefundRequest.setAuditState(0);
        orderRefundRequestMapper.insert(orderRefundRequest);
        OrderNegotiationRecord orderNegotiationRecord=new OrderNegotiationRecord();
        if (orderRefundRequest.getType()==1){
            orderNegotiationRecord.setTitle("买家发起了退货申请");
        }else {
            orderNegotiationRecord.setTitle("买家发起了换货申请");
        }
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

//        if (order.getType()==2){
//            QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
//            queryWrapper.eq("order_id",order.getId());
//            JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectOne(queryWrapper);
//            jwSemesterCourseUser.setState(2);
//            jwSemesterCourseUserMapper.updateById(jwSemesterCourseUser);
//        }
    }

    @Override
    public void qxsh(OrderRefundRequest orderRefundRequest) {
        Order order = orderMapper.selectById(orderRefundRequest.getOrderId());
        if (order.getOrderState()<11 || order.getOrderState()>22){
            throw new MyException("操作失败:状态错误");
        }

        order.setSqshz(0);
        order.setOrderState(2);
        orderMapper.updateById(order);

        QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id",orderRefundRequest.getOrderId());
        orderRefundRequestMapper.delete(queryWrapper);

        QueryWrapper<OrderNegotiationRecord> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("order_id",orderRefundRequest.getOrderId());
        orderNegotiationRecordMapper.delete(queryWrapper1);
    }

    @Override
    public void txydh(OrderRefundRequest orderRefundRequest) {
        Order order = orderMapper.selectById(orderRefundRequest.getId());
//        if (order.getOrderState()!=21 && order.getOrderState()!=22 ){
//            throw new MyException("操作失败:状态错误");
//        }
        order.setOrderState(orderRefundRequest.getOrderState());
        orderMapper.updateById(order);

        QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id",orderRefundRequest.getId());
        queryWrapper.orderByDesc("id");
        List<OrderRefundRequest> orderRefundRequests = orderRefundRequestMapper.selectList(queryWrapper);
        if (orderRefundRequests.size()>0){
            OrderRefundRequest orderRefundRequest1 = orderRefundRequests.get(0);
            orderRefundRequest1.setYhWlName(orderRefundRequest.getYhWlName());
            orderRefundRequest1.setYhWlNumber(orderRefundRequest.getYhWlNumber());
            orderRefundRequestMapper.updateById(orderRefundRequest1);
        }


        OrderNegotiationRecord orderNegotiationRecord=new OrderNegotiationRecord();

        orderNegotiationRecord.setTitle("买家填写了运单号");
        orderNegotiationRecord.setType(0);
        orderNegotiationRecord.setOrderId(orderRefundRequest.getId());
        orderNegotiationRecordMapper.insert(orderNegotiationRecord);
    }

    @Override
    public void qrsh(OrderRefundRequest orderRefundRequest) {
        Order order = orderMapper.selectById(orderRefundRequest.getId());
        order.setOrderState(orderRefundRequest.getOrderState());
        orderMapper.updateById(order);

        QueryWrapper<OrderRefundRequest> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("order_id",orderRefundRequest.getId());
        OrderRefundRequest orderRefundRequest1 = orderRefundRequestMapper.selectOne(queryWrapper);
        orderRefundRequest1.setHhhshsjTime(new Date());
        orderRefundRequestMapper.updateById(orderRefundRequest1);
    }

    @Override
    public OrderRefundRequest cdshly(Long orderId) {
        OrderRefundRequest cdshly = orderRefundRequestMapper.cdshly(orderId);
        if (cdshly==null){
            cdshly=new OrderRefundRequest();
        }
        Order order = orderMapper.selectById(orderId);
        cdshly.setRefundPrice(order.getRefundPrice());
        return cdshly;
    }
}
