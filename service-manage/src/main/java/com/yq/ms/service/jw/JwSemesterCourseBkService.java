package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.CxbkkcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterCourseBk;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-补课课程 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
public interface JwSemesterCourseBkService extends IService<JwSemesterCourseBk> {

    List<CxbkkcDto> cxbkkc(JwSemesterCourseBk jwSemesterCourseBk);

    List<JwSemesterCourseBk> cxqrbkkc(JwSemesterCourseBk jwSemesterCourseBk);

    List<CxbkkcDto> cxbkjg(JwSemesterCourseBk jwSemesterCourseBk);

    IPage<JwSemester> cxxybkxq(PageVo vo);
}
