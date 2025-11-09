package com.yq.ms.service.order;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.order.Order;
import com.yq.ms.vo.OrderPageVo;
import com.yq.ms.vo.OrderVo;

import java.util.Map;

/**
 * <p>
 * 用户订单信息冗余表 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderService extends IService<Order> {

    OrderDto getSp(OrderPageVo orderPageVo);

    void xxsh(Order order);
    IPage<OrderDto> pageSpUser(OrderPageVo orderPageVo);



    Map<String,Object> add(OrderVo orderVo);

    IPage<OrderDto> pageSp(OrderPageVo orderPageVo);

    /**
     * 取消订单
     * */
    void qxdd(Long orderId);
    /**
     * 获取支付信息
     * */
    Map<String,Object> hqzfxx(Long orderId);

    /**
     * 查询支付状态
     * */
    OrderDto cxzfzt(OrderPageVo orderPageVo);
    /**
     * 订单确认收货
     * */
    void ddqrsh(Long id);

    void qxdd(Order order);
}
