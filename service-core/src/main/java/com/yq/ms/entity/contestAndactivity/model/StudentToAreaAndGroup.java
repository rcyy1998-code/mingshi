package com.yq.ms.entity.contestAndactivity.model;

import com.yq.ms.entity.contestAndactivity.AreaContestPalace;
import com.yq.ms.entity.contestAndactivity.RegistrationGroup;
import lombok.Data;

@Data
public class StudentToAreaAndGroup {
 private AreaContestPalace areaContestPalace;

 private RegistrationGroup registrationGroup;

 /**
  * 是否需要修改   0-不需要  1-需要
  */
 private Integer isModify;
}
