package com.yq.ms.mapper.order;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.order.OrderDetails;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 商品-订单详细信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderDetailsMapper extends BaseMapper<OrderDetails> {

    /**
     * 订单商品列表
     * */
    List<OrderDetails> ddsplb(Long id);
    @Select("SELECT count(*) FROM t_order_details tod left join t_order o on tod.order_id = o.id  WHERE tod.is_delete=0 AND tod.gl_id=#{id} And o.pay_state=1")
    Long count(@Param("id") Long id);
}
