package com.yq.ms.service.order.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.order.OrderDetails;
import com.yq.ms.mapper.order.OrderDetailsMapper;
import com.yq.ms.service.order.OrderDetailsService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 商品-订单详细信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Service
public class OrderDetailsServiceImpl extends ServiceImpl<OrderDetailsMapper, OrderDetails> implements OrderDetailsService {

}
