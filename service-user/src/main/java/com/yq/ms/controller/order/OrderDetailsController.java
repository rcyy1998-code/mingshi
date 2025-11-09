package com.yq.ms.controller.order;


import com.yq.ms.service.order.OrderDetailsService;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-订单详细信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@RestController
@RequestMapping("/order-details")
public class OrderDetailsController {

    @Resource
    OrderDetailsService orderDetailsService;
}

