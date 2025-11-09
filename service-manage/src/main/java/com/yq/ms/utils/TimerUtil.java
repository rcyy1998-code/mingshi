package com.yq.ms.utils;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.order.Order;
import com.yq.ms.mapper.order.OrderMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;


@Component
public class TimerUtil {


    @Resource
    OrderMapper orderMapper;

    @Scheduled(cron = "0 0 1 * * ?")
    public void a(){

    }
//    @Scheduled(fixedRate = 1000)
//    public void b(){
//        QueryWrapper<Order> queryWrapper=new QueryWrapper<>();
//        queryWrapper.in("order_state",1,52);
//        queryWrapper.le("create_time",DateTimeUtil.getDateBefore(new Date(),15));
//
//        List<Order> orders = orderMapper.selectList(queryWrapper);
//        for (int i = 0; i < orders.size(); i++) {
//            Order order = orders.get(i);
//            if (order.getOrderState()==1){
//                order.setOrderState(2);
//            }else {
//                order.setOrderState(100);
//            }
//            orderMapper.updateById(order);
//        }
//    }

}
