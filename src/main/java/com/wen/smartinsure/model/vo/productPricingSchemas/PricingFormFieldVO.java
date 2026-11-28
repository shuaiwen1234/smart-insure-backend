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
public class PricingFormFieldVO {

    private String key;

    private String label;

    private String type;

    private Boolean required;

    // 数字类型字段的最小值、最大值
    private Integer min;

    private Integer max;

    // 选项引用，例如 plan_options
    @JsonProperty("options_ref")
    private String optionsRef;

    // 选项可能是对象，也可能是数字
    private List<Object> options;
}