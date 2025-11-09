package com.yq.ms.controller.order;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.order.OrderNegotiationRecord;
import com.yq.ms.service.order.OrderNegotiationRecordService;
import com.yq.ms.vo.OrderVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 订单-协商记录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@RestController
@RequestMapping("/order-negotiation-record")
public class OrderNegotiationRecordController {

    @Resource
    OrderNegotiationRecordService orderNegotiationRecordService;

    @PostMapping("/all")
    public ApiResult add(@RequestBody OrderVo vo) {
        List<OrderNegotiationRecord> all = orderNegotiationRecordService.all(vo.getId());
        return ApiResult.ok().data(all);
    }
}

