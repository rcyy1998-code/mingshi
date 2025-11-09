package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.dto.CxbkkcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterCourseBk;
import com.yq.ms.mapper.jw.JwSemesterCourseBkMapper;
import com.yq.ms.service.jw.JwSemesterCourseBkService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-补课课程 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
@Service
@Transactional
public class JwSemesterCourseBkServiceImpl extends ServiceImpl<JwSemesterCourseBkMapper, JwSemesterCourseBk> implements JwSemesterCourseBkService {

    @Resource
    JwSemesterCourseBkMapper jwSemesterCourseBkMapper;
    @Override
    public List<CxbkkcDto> cxbkkc(JwSemesterCourseBk jwSemesterCourseBk) {
        List<CxbkkcDto> cxbkkc = jwSemesterCourseBkMapper.cxbkkc(jwSemesterCourseBk);

        for (int i = 0; i < cxbkkc.size(); i++) {
            CxbkkcDto cxbkkcDto = cxbkkc.get(i);
            cxbkkcDto.setBkrs(jwSemesterCourseBkMapper.cxbkkc1(cxbkkcDto.getSemesterId(),cxbkkcDto.getOrganizationId(),cxbkkcDto.getCourseId()));
            cxbkkcDto.setZdkc(jwSemesterCourseBkMapper.cxbkkc2(cxbkkcDto.getSemesterId(),cxbkkcDto.getOrganizationId(),cxbkkcDto.getCourseId()));
        }
        return cxbkkc;
    }

    @Override
    public List<JwSemesterCourseBk> cxqrbkkc(JwSemesterCourseBk jwSemesterCourseBk) {
        List<JwSemesterCourseBk> cxbkkc = jwSemesterCourseBkMapper.cxqrbkkc(jwSemesterCourseBk);
        return cxbkkc;
    }

    @Override
    public List<CxbkkcDto> cxbkjg(JwSemesterCourseBk jwSemesterCourseBk) {
        List<CxbkkcDto> cxbkjg = jwSemesterCourseBkMapper.cxbkjg(jwSemesterCourseBk);
        return cxbkjg;
    }

    @Override
    public IPage<JwSemester> cxxybkxq(PageVo vo) {
        IPage<JwSemester> iPage=new Page<>(vo.getPage(), vo.getSize());
        jwSemesterCourseBkMapper.cxxybkxq(iPage,vo.getId());
        return iPage;
    }
}
