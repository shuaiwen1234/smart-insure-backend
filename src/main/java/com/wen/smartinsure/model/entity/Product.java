package com.wen.smartinsure.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("products")
public class Product {
    /**
     * 产品id
     */
    private Long id;
    /**
     * 产品名称
     */
    private String name;
    /**
     * 主条款文件名 包含.pdf后缀
     */
    private String clauseName;
    /**
     * 险种分类 如医疗 重疾 意外 寿险
     * 详情见枚举类
     */
    private String category;
    /**
     * 承保保险公司
     */
    private String insurer;
    /**
     * 产品展示图片地址
     */
    private String imageUrl;
    /**
     * 产品简介
     */
    private String description;
    /**
     * 产品公开的最低年缴保费参考
     */
    private BigDecimal minPremium;
    /**
     * 产品公开的最高年缴保费参考
     */
    private BigDecimal maxPremium;
    /**
     * 使用人群说明
     */
    private String targetGroup;
    /**
     * 产品亮点列表
     */
    private String[] highlights;
    /**
     * 产品状态 默认为 active
     */
    private String status;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 修改时间
     */
    private Date updateTime;

}
