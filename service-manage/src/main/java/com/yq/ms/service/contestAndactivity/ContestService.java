package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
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


    void add(ContestModel contestModel);

    ContestModel  cupDetail(Long id);

    IPage<Contest> examineList(PageVo vo);

    Contest matchDetail(Long id);

    void addNew(ContestModel contest);

    void editNew(ContestModel contestModel);

    IPage<Contest> passContestList(EventDynamicsModel eventDynamicsModel);

    List<ActivityData> contestEvery(EventDynamicsModel eventDynamicsModel);

    List<ActivityData> contestEveryDetail(EventDynamicsModel eventDynamicsModel,List<String> time);

    IPage<StudentRegistration> contestEveryUser(EventDynamicsModel eventDynamicsModel);

    StudentToAreaAndGroup student(StudentRegistration student);

    Contest details(Long id);
}
