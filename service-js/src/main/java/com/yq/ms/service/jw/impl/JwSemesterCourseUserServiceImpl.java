package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.service.jw.JwCourseService;
import com.yq.ms.service.jw.JwSemesterCourseUserService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学员 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Service
@Transactional
public class JwSemesterCourseUserServiceImpl extends ServiceImpl<JwSemesterCourseUserMapper, JwSemesterCourseUser> implements JwSemesterCourseUserService {

    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwCourseService jwCourseService;

    @Override
    public IPage<JwSemesterCourseUserDto> page(JwSemesterCourseUserVo vo) {
        IPage<JwSemesterCourseUserDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        vo.setUserId(UserThreadLocal.get().getId());
//        if (vo.getDqrq()==null){
//            vo.setDqrq(DateTimeUtil.getStrDateTime3(new Date()));
//        }
        if (vo.getKsrq()==null){
            vo.setKsrq(DateTimeUtil.getStrDateTime3(new Date()));
            vo.setJsrq(DateTimeUtil.getStrDateTime3(new Date()));
        }

        jwSemesterCourseUserMapper.page(iPage,vo);
        return iPage;
    }
    @Override
    public List<QdlbDto> qdxy(JwSemesterCourseUser jwSemesterCourseUser) {
        List<QdlbDto> qdxy = jwSemesterCourseUserMapper.qdxy(jwSemesterCourseUser.getId(),null);
        return qdxy;
    }

    @Override
    public List<QdlbDto> gqxy(JwSemesterCourseUser jwSemesterCourseUser) {
        List<QdlbDto> gqxy = jwSemesterCourseUserMapper.gqxy(jwSemesterCourseUser.getId(),null);
        return gqxy;
    }

    @Override
    public List<QdlbDto> qjxy(JwSemesterCourseUser jwSemesterCourseUser) {
        List<QdlbDto> qdxy = jwSemesterCourseUserMapper.qjxy(jwSemesterCourseUser.getId(),null);
        return qdxy;
    }

    @Override
    public List<QdlbDto> qdlb(JwSemesterCourseUser jwSemesterCourseUser) {
        List<QdlbDto> qdlb = jwSemesterCourseUserMapper.qdlb(jwSemesterCourseUser.getId(),null);
        return qdlb;
    }

    @Override
    public JwSemesterCourseUserDto get(Long id) {
        IPage<JwSemesterCourseUserDto> iPage=new Page<>(1,1);
        JwSemesterCourseUserVo vo=new JwSemesterCourseUserVo();
        vo.setJcuId(id);
        vo.setUserId(UserThreadLocal.get().getId());
        jwSemesterCourseUserMapper.page(iPage,vo);
        JwSemesterCourseUserDto jwSemesterCourseUserDto = iPage.getRecords().get(0);
        if (jwSemesterCourseUserDto.getId()==null){
            JwCourse course = jwCourseService.get(jwSemesterCourseUserDto.getJsccId());
            jwSemesterCourseUserDto.setJwCourse(course);
        }else {
            JwCourse course = jwCourseService.byJsctId(jwSemesterCourseUserDto.getId());
            jwSemesterCourseUserDto.setJwCourse(course);
        }

        return jwSemesterCourseUserDto;
    }

    @Override
    public List<JwSemesterCourseUserDto> kcb(JwSemesterCourseUserVo vo) {
        vo.setUserId(UserThreadLocal.get().getId());
        List<JwSemesterCourseUserDto> kcb = jwSemesterCourseUserMapper.kcb(vo);
        return kcb;
    }
}
