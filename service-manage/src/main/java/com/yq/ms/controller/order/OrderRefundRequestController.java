package com.yq.ms.controller.order;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.order.OrderRefundRequest;
import com.yq.ms.service.order.OrderRefundRequestService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 订单-退款申请 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@RestController
@RequestMapping("/order-refund-request")
public class OrderRefundRequestController {

    @Resource
    OrderRefundRequestService orderRefundRequestService;

    @PostMapping("/audit")
    public ApiResult audit(@RequestBody OrderRefundRequest orderRefundRequest) {
        orderRefundRequestService.audit(orderRefundRequest);
        return ApiResult.ok();
    }
    @PostMapping("/add")
    public ApiResult add(@RequestBody OrderRefundRequest orderRefundRequest) {
        orderRefundRequestService.add(orderRefundRequest);
        return ApiResult.ok();
    }
    @PostMapping("/cdshly")
    public ApiResult cdshly(@RequestBody OrderRefundRequest orderRefundRequest) {
        OrderRefundRequest cdshly = orderRefundRequestService.cdshly(orderRefundRequest.getId());
        return ApiResult.ok().data(cdshly);
    }
}

