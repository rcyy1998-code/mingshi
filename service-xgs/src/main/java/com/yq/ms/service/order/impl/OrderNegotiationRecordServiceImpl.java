package com.yq.ms.service.order.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.order.OrderNegotiationRecord;
import com.yq.ms.mapper.order.OrderNegotiationRecordMapper;
import com.yq.ms.service.order.OrderNegotiationRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 订单-协商记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Service
public class OrderNegotiationRecordServiceImpl extends ServiceImpl<OrderNegotiationRecordMapper, OrderNegotiationRecord> implements OrderNegotiationRecordService {

    @Resource
    OrderNegotiationRecordMapper orderNegotiationRecordMapper;
    @Override
    public List<OrderNegotiationRecord> all(Long orderId) {
        List<OrderNegotiationRecord> all = orderNegotiationRecordMapper.all(orderId);
        return all;
    }
}
