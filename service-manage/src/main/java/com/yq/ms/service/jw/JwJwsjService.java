package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.entity.jw.JwJwsj;

/**
 * <p>
 * 教务-教委时间 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwJwsjService extends IService<JwJwsj> {


    void add(JwJwsj jwJwsj);
    void update(JwJwsj jwJwsj);
    void updateZt(JwJwsj jwJwsj);
    void delete(JwJwsj jwJwsj);
    IPage<JwJwsj> page(PageVo pageVo);
    JwJwsj cxqydjwsj(JwJwsj jwJwsj);
}
