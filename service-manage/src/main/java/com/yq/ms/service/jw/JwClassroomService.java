package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroom;
import com.yq.ms.vo.CommodityTypeVo;

/**
 * <p>
 * 教务-教室管理 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwClassroomService extends IService<JwClassroom> {

    void add(JwClassroom jwClassroom);
    void delete(JwClassroom jwClassroom);
    void update(JwClassroom jwClassroom);
    IPage<JwClassroom> page(PageVo pageVo);
}
