package com.yq.ms.service.dynamic;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.vo.DynamicInformationVo;

import java.util.List;

/**
 * <p>
 * 动态-动态信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface DynamicInformationService extends IService<DynamicInformation> {

    IPage<DynamicInformation> page(DynamicInformationVo vo);

    List<DynamicInformation> list(DynamicInformationVo vo);
    List<DynamicInformation> cxsclb();

    DynamicInformation get(Long id);

    /**
     * 添加数量
     * */
    void tjzfsl(DynamicInformationVo vo);
    void tjcksl(DynamicInformationVo vo);
}
