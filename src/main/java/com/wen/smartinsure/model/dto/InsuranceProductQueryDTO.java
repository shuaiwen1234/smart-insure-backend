package com.wen.smartinsure.model.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class InsuranceProductQueryDTO {

    /**
     * 产品的分类 至少选择一个
     */
    private List<String> categories;

    /**
     * 价格 只返回 min_premium < premium_min 的产品
     */
    private BigDecimal premium_min;

    /**
     * 每个险种最多返回的数量
     */
    private Integer limit_per_category = 5;
}