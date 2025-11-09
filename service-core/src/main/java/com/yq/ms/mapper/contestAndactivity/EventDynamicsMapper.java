package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.contestAndactivity.EventDynamics;
import com.yq.ms.vo.CommodityInformationVo;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * 赛事动态 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface EventDynamicsMapper extends BaseMapper<EventDynamics> {
    //查询列表
    IPage<EventDynamics> selPage(@Param("page") IPage<EventDynamics> page,
                                 @Param("contestName")String contestName,
                                 @Param("eventName")String eventName,
                                 @Param("organizationId")Long organizationId,
                                 @Param("examineType")Integer examineType);
    //小程序查询
    IPage<EventDynamics> selUserPage(@Param("page") IPage<EventDynamics> page,
                                 @Param("contestName")String contestName,@Param("organizationId") Long organizationId,
                                     @Param("dynamicType") Integer dynamicType,@Param("contestId") Long contestId);
    //后台详情
    EventDynamics detail( @Param("dynamicsId")Long dynamicsId);
    //小程序详情
    EventDynamics detailApp(@Param("dynamicsId")Long dynamicsId,@Param("userId")Long userId);


    IPage<CommodityInformation> page(IPage<CommodityInformation> iPage, @org.apache.ibatis.annotations.Param("v") CommodityInformationVo pageVo);
}
