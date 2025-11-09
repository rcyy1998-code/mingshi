package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.dto.KcjhDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterMapper;
import com.yq.ms.service.jw.JwSemesterCourseService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwSemesterCourseVo;
import com.yq.ms.vo.KcjhVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 * 教务-学期-课程 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
@Transactional
public class JwSemesterCourseServiceImpl extends ServiceImpl<JwSemesterCourseMapper, JwSemesterCourse> implements JwSemesterCourseService {

    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterMapper jwSemesterMapper;
    @Override
    public List<Map<String,Object>> cckc(JwSemesterCourse jwSemesterCourse) {
        List<Map<String,Object>> list=new ArrayList<>();
        JwSemester jwSemester = jwSemesterMapper.selectById(jwSemesterCourse.getSemesterId());
        if (jwSemester.getType()!=1){
            return list;
        }
        List<Organization> all = jwSemesterCourseMapper.all(jwSemesterCourse);
        for (int i = 0; i < all.size(); i++) {
            Map<String,Object> map=new HashMap<>();
            map.put("name",all.get(i).getName());
            jwSemesterCourse.setOrganizationId(all.get(i).getId());
            List<JwSemesterCourse> cckc = jwSemesterCourseMapper.cckc(jwSemesterCourse);
            map.put("list",cckc);
            list.add(map);
        }

        return list;
    }

    @Override
    public IPage<KcjhDto> kcjh(KcjhVo vo) {
        IPage<KcjhDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseMapper.kcjh(iPage,vo);
        return iPage;
    }

    @Override
    public KcjhDto kcjhxq(KcjhVo vo) {
        vo.setPage(1);
        vo.setSize(1);
        IPage<KcjhDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseMapper.kcjh(iPage,vo);
        return iPage.getRecords().get(0);
    }

    @Override
    public IPage<JwCourse> cxsykc(JwSemesterCourseVo vo) {
        IPage<JwCourse> iPage=new Page<>(vo.getPage(),vo.getSize());
        vo.setD(DateTimeUtil.getStrDateTime3(new Date()));
        jwSemesterCourseMapper.cxsykc(iPage,vo);
        return iPage;
    }
}
