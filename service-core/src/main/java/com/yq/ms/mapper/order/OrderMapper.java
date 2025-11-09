package com.yq.ms.mapper.order;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.permission.vo.UserVo;
import com.yq.ms.vo.OrderPageVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 用户订单信息冗余表 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
public interface OrderMapper extends BaseMapper<Order> {

    IPage<OrderDto> pageSp(IPage<OrderDto> iPage, @Param("v") OrderPageVo orderPageVo);
    IPage<OrderDto> pageSpUser(IPage<OrderDto> iPage, @Param("v") OrderPageVo orderPageVo);
    IPage<OrderDto> pageSpHt(IPage<OrderDto> iPage, @Param("v") OrderPageVo orderPageVo);
    OrderDto getSp(Long id);
    OrderDto getSpHt(Long id);
    OrderDto getSpByOrderCode(String orderCode);


    Long spsum(@Param("v") UserVo v);
    Double spsum1(@Param("v") UserVo v);
}
