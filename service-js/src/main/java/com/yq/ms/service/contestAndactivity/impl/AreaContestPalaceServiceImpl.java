package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.AreaContestPalace;
import com.yq.ms.mapper.contestAndactivity.AreaContestPalaceMapper;
import com.yq.ms.service.contestAndactivity.AreaContestPalaceService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * <p>
 * 赛区关联地区或者少年宫表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class AreaContestPalaceServiceImpl extends ServiceImpl<AreaContestPalaceMapper, AreaContestPalace> implements AreaContestPalaceService {
    @Resource
    AreaContestPalaceMapper areaContestPalaceMapper;

    @Override
    public void add(AreaContestPalace area) {
        if (Objects.isNull(area.getId())) {
            String str = area.getAreaIds().toString();
            String replace = str.replace("[", "");
            String replace1 = replace.replace("]", "");
            if (area.getAreaOrPlace() == 0)
                area.setAreaId(replace1);
            else
                area.setPalaceId(replace1);
            areaContestPalaceMapper.insert(area);
        }else {
            if (area.getAreaIds().size()>0){
                String str = area.getAreaIds().toString();
                String replace = str.replace("[", "");
                String replace1 = replace.replace("]", "");
                if (area.getAreaOrPlace() == 0)
                    area.setAreaId(replace1);
                else
                    area.setPalaceId(replace1);
            }
            areaContestPalaceMapper.updateById(area);
        }
    }
}
