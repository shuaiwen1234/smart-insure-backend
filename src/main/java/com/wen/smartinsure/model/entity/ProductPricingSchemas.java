package com.wen.smartinsure.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.wen.smartinsure.model.vo.productPricingSchemas.PricingFormSchemaVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

/**
 * @author a1472
 * 这个类是产品动态保费试算表单实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
//@TableName(autoResultMap = true)
public class ProductPricingSchemas {
    /**
     * 主键
     */
    private UUID id;
    /**
     * 所属产品id
     */
    private Long productId;
    /**
     * 试算业务场景
     */
    private String scenario;
    /**
     * 模板版本
     */
    private String schemaVersion;
    /**
     * 返回给前端的动态表单
     * 这里在数据库里的字段类型是json 不会自动映射为PricingFormSchemaVO类型的数据
     * 可以通过@TableName(autoResultMap = true)和@TableField(typeHandler = JacksonTypeHandler.class)自动映射
     * 或者直接存字符串 存和取的时候自己手动转换
     */
    //@TableField(typeHandler = JacksonTypeHandler.class)
    private String  schemaJson;
    /**
     * 模板哈希
     */
    private String schemaHash;
    /**
     * 模板状态
     */
    private String status;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 启用时间
     */
    private Date activateTime;
}
