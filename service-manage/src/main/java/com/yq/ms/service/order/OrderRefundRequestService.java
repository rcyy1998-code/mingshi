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
     * 审核申请
     * */
    void audit(OrderRefundRequest orderRefundRequest);

    void add(OrderRefundRequest orderRefundRequest);
    OrderRefundRequest cdshly(Long orderId);
}
