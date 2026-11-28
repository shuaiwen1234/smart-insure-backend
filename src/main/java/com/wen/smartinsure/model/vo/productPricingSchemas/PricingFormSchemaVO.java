package com.wen.smartinsure.model.vo.productPricingSchemas;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author a1472
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PricingFormSchemaVO {

    private String title;
    private List<Object> rules;

    // 保障计划选项
    @JsonProperty("plan_options")
    private List<PricingOptionVO> planOptions;

    private List<PricingFormFieldVO> fields;
}