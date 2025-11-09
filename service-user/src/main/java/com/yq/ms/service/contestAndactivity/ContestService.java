package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.ContestFormTeam;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.MyContestModel;
import com.yq.ms.entity.contestAndactivity.model.StudentToAreaAndGroup;

import java.util.List;

/**
 * <p>
 * 赛事表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface ContestService extends IService<Contest> {
    Contest  cupDetail(Long id);

    ContestModel matchDetail(Long id);

    IPage<Contest> selectpage(PageVo pageVo);

    ContestModel cupDetails(Long id);

    List<MyContestModel> myPage(EventDynamicsModel pageVo);

    StudentToAreaAndGroup student(StudentRegistration student);

    StudentToAreaAndGroup studentTeam(ContestFormTeam team);

    StudentRegistration studentTeamToForm(ContestFormTeam team);
}
