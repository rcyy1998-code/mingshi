package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.AreaContestPalace;

/**
 * <p>
 * 赛区关联地区或者少年宫表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface AreaContestPalaceService extends IService<AreaContestPalace> {


    void add(AreaContestPalace areaContestPalace);
}
