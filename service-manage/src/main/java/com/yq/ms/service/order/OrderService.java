package com.yq.ms.service.order;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.permission.vo.UserVo;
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

    IPage<OrderDto> pageSp(OrderPageVo orderPageVo);
    void pageSpDaochu(OrderPageVo orderPageVo);
    OrderDto getSp(OrderPageVo orderPageVo);

    /**
     * 填写运单号
     * */
    void txydh(Order order);

    /**
     * 选择退换货之后，平台确认收货
     * */
    void qrsh(Order order);
    void qrsh1(Order order);
    /**
     * 选择退换货之后，平台确认收货，再次发货
     * */
    void zcfh(Order order);

    /**
     * 退款
     * */
    void tuikuan(Order order);

    void jfspqrsh(Order order);

    void xxqrzf(Order order);

    Order get(Long id);

    Map<String,Object> cxhxjl(Long id);

    Long spsum(UserVo vo);
    Double spsum1(UserVo vo);
}
