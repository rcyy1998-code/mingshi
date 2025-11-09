package com.yq.ms.mapper.order;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.order.OrderRefundRequest;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 订单-退款申请 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderRefundRequestMapper extends BaseMapper<OrderRefundRequest> {

    @Select("SELECT * FROM t_order_refund_request WHERE order_id=#{orderId} ORDER BY id DESC LIMIT 0,1")
    OrderRefundRequest cdshly(Long orderId);

    @Delete("DELETE FROM t_order_refund_request WHERE order_id=#{orderId} ")
    Long deleteByOrderId(Long orderId);
}
