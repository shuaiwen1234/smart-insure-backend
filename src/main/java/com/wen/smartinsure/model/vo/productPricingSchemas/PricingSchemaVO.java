package com.wen.smartinsure.model.vo.productPricingSchemas;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author a1472
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PricingSchemaVO {

    /**
     * @JsonProperty("schema_version") 是 Jackson 提供的注解，用来指定 Java 字段在 JSON 中对应的属性名称。
     *  就是在序列化和反序列化时使用指定的名称
     */
    @JsonProperty("product_id")
    private Long productId;

    private String scenario;

    @JsonProperty("schema_version")
    private String schemaVersion;

    private PricingFormSchemaVO schema;
}