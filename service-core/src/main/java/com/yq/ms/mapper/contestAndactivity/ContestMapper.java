package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.MyContestModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 赛事表 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface ContestMapper extends BaseMapper<Contest> {

    //IPage<MyContestModel> myPage(@Param("page")IPage<MyContestModel> page, @Param("model") EventDynamicsModel model);
    List<MyContestModel> myPage(@Param("model") EventDynamicsModel model);

    List<MyContestModel> myPageToOne(@Param("model") EventDynamicsModel model);
    Integer contestEvery(@Param("contestId")Long contestId, @Param("date")String date);

    IPage<StudentRegistration> contestEveryUser(@Param("page")IPage<StudentRegistration> page,
                                                @Param("contestId")Long contestId, @Param("date") String date,@Param("type")Integer type);

    List<MyContestModel> xgscontest(@Param("model") EventDynamicsModel model);
}
