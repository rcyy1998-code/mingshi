package com.yq.ms.service.dynamic;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.vo.DynamicInformationVo;

/**
 * <p>
 * 动态-动态信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface DynamicInformationService extends IService<DynamicInformation> {

    void add(DynamicInformation dynamicInformation);
    void update(DynamicInformation dynamicInformation);
    void delete(DynamicInformation dynamicInformation);
    void audit(DynamicInformation dynamicInformation);
    IPage<DynamicInformation> page(DynamicInformationVo vo);

    DynamicInformation get(Long id);
}
