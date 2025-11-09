package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.order.Order;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 教务-课程-时间表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
@Transactional
public class JwSemesterCourseTimetableServiceImpl extends ServiceImpl<JwSemesterCourseTimetableMapper, JwSemesterCourseTimetable> implements JwSemesterCourseTimetableService {

    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;

    @Override
    public IPage<JwSemesterCourseTimetableDto> jskclb(JwSemesterCourseTimetableVo vo) {
        vo.setTeacherId(UserThreadLocal.get().getTeacherId());
        IPage<JwSemesterCourseTimetableDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseTimetableMapper.jskclb(iPage,vo);
        return iPage;
    }
    @Override
    public IPage<JwSemesterCourseTimetableDto> jskclbej(JwSemesterCourseTimetableVo vo) {
        vo.setTeacherId(UserThreadLocal.get().getTeacherId());
        IPage<JwSemesterCourseTimetableDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseTimetableMapper.jskclbej(iPage,vo);
        return iPage;
    }

    @Override
    public List<Map<String, Object>> cxjskc(JwSemesterCourseTimetableVo vo) {
        List<Map<String, Object>> list=new ArrayList<>();

        Long teacherId = UserThreadLocal.get().getTeacherId();
        Integer year = vo.getYear();
        Integer month = vo.getMonth();
        String ksrq=vo.getYear()+"-"+vo.getMonth()+"-01";
        String jsrq="";
        if (vo.getMonth()<12){
            month+=1;
            jsrq=year+"-"+month+"-01";
        }else {
            month=1;
            year+=1;
            jsrq=year+"-"+month+"-01";
        }
        Date ks = DateTimeUtil.toSimpleDate(ksrq);
        Date js = DateTimeUtil.toSimpleDate(jsrq);
        Integer day=1;
        //0-没有课；1-已考勤  2-未到时间  3-缺勤
        while (ks.compareTo(js)==-1){
            Map<String, Object> map=new HashMap<>();
            List<JwSemesterCourseTimetable> cxqdqk = jwSemesterCourseTimetableMapper.cxqdqk(teacherId, DateTimeUtil.getStrDateTime3(ks));
            if (cxqdqk==null || cxqdqk.size()==0){//当天没有课
                map.put("state",0);//没有课
            }else{

                if (ks.compareTo(new Date())==1){

                    Integer state=1;
                    for (int i = 0; i < cxqdqk.size(); i++) {
                        if (cxqdqk.get(i).getQdId()==null){
                            state=2;
                            break;
                        }
                    }
                    map.put("state",state);//缺勤
                }else {

                    Integer state=1;
                    for (int i = 0; i < cxqdqk.size(); i++) {
                        if (cxqdqk.get(i).getQdId()==null){
                            state=3;
                            break;
                        }
                    }
                    map.put("state",state);//缺勤
                }
                map.put("id",cxqdqk.get(0).getTimetableId());
            }
            map.put("day",day);
            map.put("year",vo.getYear());
            map.put("month",vo.getMonth());
            map.put("zj",DateTimeUtil.zhouji(ks));
            list.add(map);
            day++;
            ks=DateTimeUtil.getDateAfter(ks,1);
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> kqjl(JwSemesterCourseTimetableVo vo) {

        Long teacherId = UserThreadLocal.get().getTeacherId();
        List<Map<String, Object>> kqjl = jwSemesterCourseTimetableMapper.kqjl(teacherId,vo.getRq());
        Date simpleDate = DateTimeUtil.toSimpleDate(vo.getRq());
        boolean a= simpleDate.compareTo(new Date())==1;
        for (int i = 0; i < kqjl.size(); i++) {
            Map<String, Object> map = kqjl.get(i);
            if (map.get("qdId")!=null){
                kqjl.get(i).put("state",1);
            }else {
                if (a){
                    kqjl.get(i).put("state",2);//还没到签到时间
                }else {
                    kqjl.get(i).put("state",3);//缺勤
                }
            }
        }
        return kqjl;
    }
}
