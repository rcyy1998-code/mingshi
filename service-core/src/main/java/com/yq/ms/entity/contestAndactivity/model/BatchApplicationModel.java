package com.yq.ms.entity.contestAndactivity.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class BatchApplicationModel {
    private String name;
    private String idCord;
    private String phone;
    private String area;
    @JSONField(serialize = false)
    private MultipartFile file;

}
