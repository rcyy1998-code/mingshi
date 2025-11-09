package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterOrganization;

import java.util.List;

/**
 * <p>
 * 教务-学期信息-关联机构 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterOrganizationService extends IService<JwSemesterOrganization> {

    void add(JwSemester jwSemester);
    void updateName(JwSemesterOrganization jwSemesterOrganization);
    void delete(JwSemesterOrganization jwSemesterOrganization);


    List<JwSemesterOrganization> all(JwSemesterOrganization jwSemesterOrganization);
}
