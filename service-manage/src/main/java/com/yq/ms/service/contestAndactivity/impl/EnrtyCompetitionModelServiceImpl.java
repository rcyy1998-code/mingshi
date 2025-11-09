package com.yq.ms.service.contestAndactivity.impl;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EnrtyCompetitionModel;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.mapper.contestAndactivity.EnrtyCompetitionModelMapper;
import com.yq.ms.service.contestAndactivity.EnrtyCompetitionModelService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 比赛报名模版表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class EnrtyCompetitionModelServiceImpl extends ServiceImpl<EnrtyCompetitionModelMapper, EnrtyCompetitionModel> implements EnrtyCompetitionModelService {
    @Resource
    EnrtyCompetitionModelMapper enrtyCompetitionModelMapper;

    @Override
    public IPage<EnrtyCompetitionModel> selectPage(PageVo pageVo) {
        IPage<EnrtyCompetitionModel> page =  new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<EnrtyCompetitionModel> wrapper =  new QueryWrapper<>();
        wrapper.eq("create_user_id",pageVo.getOrganizationId());
        if (!Objects.isNull(pageVo.getLike())&&!"".equals(pageVo.getLike()))
            wrapper.like("competition_name",pageVo.getLike());
        if (pageVo.getType()==0)
            wrapper.in("type",0,2);
        else
            wrapper.in("type",1,2);
        page =  enrtyCompetitionModelMapper.selectPage(page,wrapper);
        for (EnrtyCompetitionModel record : page.getRecords()) {
            String sss = "["+record.getForm()+"]";
            String formZi = "["+record.getFormZi()+"]";
            //List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
            List<SysDic> sysDics =JSONObject.parseArray(sss,SysDic.class);
//            JSONArray jsonArray = JSONObject.parseArray(sss);
            List<SysDicData> sysDicDataList =JSONObject.parseArray(formZi,SysDicData.class);
            //List<SysDicData> sysDicDataList =  (List<SysDicData>)JSONArray.parse(formZi);
            if (sysDicDataList.size()>0){
                for (SysDic sysDic : sysDics) {
                    ArrayList<SysDicData> sysDicData1 = new ArrayList<>();
                    for (SysDicData sysDicData : sysDicDataList) {
                        if (sysDicData.getDicId().equals(sysDic.getId()))
                            sysDicData1.add(sysDicData);
                    }
                    sysDic.setChildren(sysDicData1);
                }

            }
            //List<SysDic> sysDics =  JSONObject.parseArray(record.getForm(),SysDic.class);
            record.setModels(sysDics);
        }
        return page;
    }

    @Override
    public EnrtyCompetitionModel detail(EnrtyCompetitionModel model) {
        EnrtyCompetitionModel enrtyCompetitionModel = enrtyCompetitionModelMapper.selectById(model.getId());
        String sss = "["+enrtyCompetitionModel.getForm()+"]";
        String formZi = "["+enrtyCompetitionModel.getFormZi()+"]";
        //List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
        List<SysDic> sysDics =JSONObject.parseArray(sss,SysDic.class);
//            JSONArray jsonArray = JSONObject.parseArray(sss);
        List<SysDicData> sysDicDataList =JSONObject.parseArray(formZi,SysDicData.class);
        //List<SysDicData> sysDicDataList =  (List<SysDicData>)JSONArray.parse(formZi);
        if (sysDicDataList.size()>0){
            for (SysDic sysDic : sysDics) {
                ArrayList<SysDicData> sysDicData1 = new ArrayList<>();
                for (SysDicData sysDicData : sysDicDataList) {
                    if (sysDicData.getDicId().equals(sysDic.getId()))
                        sysDicData1.add(sysDicData);
                }
                sysDic.setChildren(sysDicData1);
            }

        }
        //List<SysDic> sysDics =  JSONObject.parseArray(record.getForm(),SysDic.class);
        enrtyCompetitionModel.setModels(sysDics);
        return enrtyCompetitionModel;
    }
}
