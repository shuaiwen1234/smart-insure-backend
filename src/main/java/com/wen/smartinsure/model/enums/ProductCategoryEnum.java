package com.wen.smartinsure.model.enums;

import org.apache.commons.lang3.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@SuppressWarnings("all")
public enum ProductCategoryEnum {

    YI_LIAO_XIAN("医疗险","medical"),
    ZHONG_JI_XIAN("重疾险","critical_illness"),
    YI_WAI_XIAN("意外险","accident"),
    SHOU_XIAN("寿险","life");




    private final String text;
    private final String value;

    ProductCategoryEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 获取值列表
     *
     * @return
     */
    public static List<String> getValues() {
        return Arrays.stream(values()).map(item -> item.value).collect(Collectors.toList());
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value
     * @return
     */
    public static ProductCategoryEnum getEnumByValue(String value) {
        if (ObjectUtils.isEmpty(value)) {
            return null;
        }
        for (ProductCategoryEnum anEnum : ProductCategoryEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }

    public String getValue() {
        return value;
    }

    public String getText() {
        return text;
    }
}
