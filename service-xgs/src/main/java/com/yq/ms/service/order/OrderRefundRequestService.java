package com.yq.ms.service.order;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.order.OrderRefundRequest;

/**
 * <p>
 * 订单-退款申请 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderRefundRequestService extends IService<OrderRefundRequest> {

    /**
     * 申请退换货
     * */
    void add(OrderRefundRequest orderRefundRequest);
    /**
     * 取消售后
     * */
    void qxsh(OrderRefundRequest orderRefundRequest);
    /**
     * 填写运单号
     * */
    void txydh(OrderRefundRequest orderRefundRequest);

    void qrsh(OrderRefundRequest orderRefundRequest);

    OrderRefundRequest cdshly(Long orderId);
}
