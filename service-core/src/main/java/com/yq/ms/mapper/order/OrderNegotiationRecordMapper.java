package com.yq.ms.mapper.order;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.order.OrderNegotiationRecord;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

/**
 * <p>
 * 订单-协商记录 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderNegotiationRecordMapper extends BaseMapper<OrderNegotiationRecord> {

    List<OrderNegotiationRecord> all(Long orderId);


    @Delete("DELETE FROM t_order_negotiation_record WHERE order_id=#{orderId} ")
    Long deleteByOrderId(Long orderId);
}
