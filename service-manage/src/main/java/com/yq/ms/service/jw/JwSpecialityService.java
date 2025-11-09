package com.yq.ms.service.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSpeciality;

/**
 * <p>
 * 教务-大类专业 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface JwSpecialityService extends IService<JwSpeciality> {

    void add(JwSpeciality jwSpeciality);
    void update(JwSpeciality jwSpeciality);
    void delete(JwSpeciality jwSpeciality);

    IPage<JwSpeciality> page(PageVo pageVo);

    IPage<JwSpeciality> pages(PageVo vo);
}
