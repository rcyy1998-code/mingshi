package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemester;

/**
 * <p>
 * 教务-学期信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterService extends IService<JwSemester> {

    Long add(JwSemester jwSemester);

    void jzpk(JwSemester jwSemester);
    void bkscpk(JwSemester jwSemester);
    void update(JwSemester jwSemester);
    void delete(JwSemester jwSemester);
    void sckbbmz(JwSemester jwSemester);
    IPage<JwSemester> page(PageVo pageVo);

    void sckbpk(JwSemester jwSemester);

    void qxpk(JwSemester jwSemester);
    void sypk(JwSemester jwSemester);

}
