package com.yq.ms.controller.contestAndactivity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EnrtyCompetitionModel;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.EnrtyCompetitionModelService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Objects;

/**
 * <p>
 * 比赛报名模版表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/enrtyCompetitionModel")
public class EnrtyCompetitionModelController {
    @Resource
    EnrtyCompetitionModelService enrtyCompetitionModelService;


    /**
     * 比赛模版列表
     * @param pageVo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<EnrtyCompetitionModel> page =  enrtyCompetitionModelService.selectPage(pageVo);
        return  ApiResult.success(page);
    }

    /**
     * 添加比赛报名模版
     * @param model
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody EnrtyCompetitionModel model) throws JsonProcessingException {
        //User user = UserThreadLocal.get();
//        model.setCreateUserId(user.getOrganizationId());
        ArrayList<SysDicData> sysDicData = new ArrayList<>();
        for (SysDic sysDic : model.getModels()) {
            if (!Objects.isNull(sysDic.getChildren())&&sysDic.getChildren().size()>0){
                for (SysDicData child : sysDic.getChildren()) {
                    sysDicData.add(child);
                }
                sysDic.setChildren(null);
            }
            sysDic.setChildren(null);
        }
        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(model.getModels());
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        model.setForm(replace1);
        if (sysDicData.size()>0) {
            ObjectMapper objectMapper1 = new ObjectMapper();
            String sysdata = objectMapper1.writeValueAsString(sysDicData);
            String replace2 = sysdata.replace("[", "");
            String replace3 = replace2.replace("]", "");
            model.setFormZi(replace3);
        }
        boolean save = enrtyCompetitionModelService.saveOrUpdate(model);
        return  ApiResult.success(save);
    }


    /**
     * 删除
     * @param model
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody EnrtyCompetitionModel model){
        boolean b = enrtyCompetitionModelService.removeById(model);
        return  ApiResult.success(b);
    }

    @PostMapping("detail")
    public ApiResult detail(@RequestBody EnrtyCompetitionModel model){
        EnrtyCompetitionModel enrtyCompetitionModel =  enrtyCompetitionModelService.detail(model);
        return  ApiResult.success(enrtyCompetitionModel);
    }


}

