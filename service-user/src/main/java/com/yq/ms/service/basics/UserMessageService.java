package com.yq.ms.service.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.UserMessage;
import com.yq.ms.entity.common.PageVo;

/**
 * <p>
 * 用户-消息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-09-21
 */
public interface UserMessageService extends IService<UserMessage> {

    IPage<UserMessage> page(PageVo vo);

}
