package com.yq.ms.controller.order;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.OrderDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.order.Order;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.vo.OrderPageVo;
import com.yq.ms.vo.OrderVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @PostMapping("/qxdd")
    public ApiResult qxdd(@RequestBody Order vo) {
        orderService.qxdd(vo);
        return ApiResult.ok();
    }
    @PostMapping("/add")
    public ApiResult add(@RequestBody OrderVo vo) {
        Map<String, Object> map = orderService.add(vo);
        return ApiResult.ok().data(map);
    }

    @PostMapping("/page/sp")
    public ApiResult pageSp(@RequestBody OrderPageVo vo) {
        IPage<OrderDto> iPage = orderService.pageSp(vo);
        return ApiResult.ok().data(iPage);
    }

    @PostMapping("/page/sp/user")
    public ApiResult pageSpUser(@RequestBody OrderPageVo vo) {
        IPage<OrderDto> iPage = orderService.pageSpUser(vo);
        return ApiResult.ok().data(iPage);
    }

    @PostMapping("/get/sp")
    public ApiResult getSp(@RequestBody OrderPageVo vo) {
        OrderDto sp = orderService.getSp(vo);
        return ApiResult.ok().data(sp);
    }

//    @PostMapping("/qxdd")
//    public ApiResult qxdd(@RequestBody OrderPageVo vo) {
//        orderService.qxdd(vo.getId());
//        return ApiResult.ok();
//    }
    @PostMapping("/hqzfxx")
    public ApiResult hqzfxx(@RequestBody OrderPageVo vo) {
        Map<String, Object> hqzfxx = orderService.hqzfxx(vo.getId());
        return ApiResult.ok().data(hqzfxx);
    }
    @PostMapping("/cxzfzt")
    public ApiResult cxzfzt(@RequestBody OrderPageVo vo) {
        OrderDto cxzfzt = orderService.cxzfzt(vo);
        return ApiResult.ok().data(cxzfzt);
    }

    @PostMapping("/ddqrsh")
    public ApiResult ddqrsh(@RequestBody OrderPageVo vo) {
        orderService.ddqrsh(vo.getId());
        return ApiResult.ok();
    }
}

