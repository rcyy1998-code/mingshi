package com.yq.ms.controller.order;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.order.Order;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.vo.OrderPageVo;
import com.yq.ms.vo.OrderVo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

/**
 * <p>
 * 用户订单信息冗余表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    OrderService orderService;


    @PostMapping("/page/sp")
    public ApiResult pageSp(@RequestBody OrderPageVo vo) {
        IPage<OrderDto> iPage = orderService.pageSp(vo);
        return ApiResult.ok().data(iPage);
    }
    @RequestMapping("/page/sp/daochu")
    public ApiResult pageSpDaochu(OrderPageVo vo) {
//        OrderPageVo vo=new OrderPageVo();
//        vo.setGlId(id);
//        Long id
        orderService.pageSpDaochu(vo);
        return ApiResult.ok();
    }
    @PostMapping("/get/sp")
    public ApiResult getSp(@RequestBody OrderPageVo vo) {
        OrderDto sp = orderService.getSp(vo);
        return ApiResult.ok().data(sp);
    }

    @PostMapping("/txydh")
    public ApiResult txydh(@RequestBody Order order) {
        orderService.txydh(order);
        return ApiResult.ok();
    }
    @PostMapping("/qrsh")
    public ApiResult qrsh(@RequestBody Order order) {
        orderService.qrsh(order);
        return ApiResult.ok();
    }
    @PostMapping("/qrsh1")
    public ApiResult qrsh1(@RequestBody Order order) {
        orderService.qrsh1(order);
        return ApiResult.ok();
    }

    @PostMapping("/zcfh")
    public ApiResult zcfh(@RequestBody Order order) {
        orderService.zcfh(order);
        return ApiResult.ok();
    }

    @PostMapping("/jfspqrsh")
    public ApiResult jfspqrsh(@RequestBody Order order) {
        orderService.jfspqrsh(order);
        return ApiResult.ok();
    }

    @PostMapping("/xxqrzf")
    public ApiResult xxqrzf(@RequestBody Order order) {
        orderService.xxqrzf(order);
        return ApiResult.ok();
    }

    @PostMapping("/get")
    public ApiResult get(@RequestBody Order order) {
        Order order1 = orderService.get(order.getId());
        return ApiResult.ok().data(order1);
    }

    @PostMapping("/cxhxjl")
    public ApiResult cxhxjl(@RequestBody Order order) {
        Map<String, Object> cxhxjl = orderService.cxhxjl(order.getId());
        return ApiResult.ok().data(cxhxjl);
    }
}

