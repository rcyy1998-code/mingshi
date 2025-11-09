package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.vo.JwFestivalVo;

/**
 * <p>
 * 教务-节假日 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwFestivalService extends IService<JwFestival> {

    void add(JwFestival jwFestival);
    void update(JwFestival jwFestival);
    void delete(JwFestival jwFestival);
    IPage<JwFestival> page(JwFestivalVo pageVo);
}
