package com.yq.ms.service.order;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.order.OrderNegotiationRecord;

import java.util.List;

/**
 * <p>
 * 订单-协商记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderNegotiationRecordService extends IService<OrderNegotiationRecord> {

    List<OrderNegotiationRecord> all(Long orderId);
}
