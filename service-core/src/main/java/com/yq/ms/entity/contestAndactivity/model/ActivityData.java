package com.yq.ms.entity.contestAndactivity.model;

import com.yq.ms.entity.contestAndactivity.Fraction;
import lombok.Data;

import java.util.List;

@Data
public class ActivityData {
    private String name;
    private Integer sum;
    private String time;
    private List<Fraction> fractions;
}
