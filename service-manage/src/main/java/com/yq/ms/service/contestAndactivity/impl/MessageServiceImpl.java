package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.Message;
import com.yq.ms.mapper.contestAndactivity.MessageMapper;
import com.yq.ms.service.contestAndactivity.MessageService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 消息表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {

}
