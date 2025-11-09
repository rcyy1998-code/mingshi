package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.Fraction;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 打分详情表（多次打分） 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface FractionService extends IService<Fraction> {



    AttendanceModel detail(Long id);

    IPage<AttendanceModel> pageToManage(EventDynamicsModel model);

    void excel(EventDynamicsModel model);
}
