package com.wen.smartinsure.service;

import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.model.dto.InsuranceProductQueryDTO;
import com.wen.smartinsure.model.vo.productPricingSchemas.PricingSchemaVO;
import com.wen.smartinsure.model.vo.product.ProductVO;

import java.util.List;

public interface ProductService {
    /**
     * 查询产品列表
     * @param category
     * @return
     */
    BaseResponse<List<ProductVO>> getProducts(String category,Integer pageNo,Integer pageSize);

    /**
     * 查询推荐的产品列表
     * @param dto
     * @return
     */
    BaseResponse<List<ProductVO>> getCandidates(InsuranceProductQueryDTO dto);

    /**
     * 根据产品的id查询产品详情
     * @param productId
     * @return
     */
    BaseResponse<ProductVO> getProductById(Long productId);

    /**
     * 这个接口的作用是获取当用户想计算某款保险的保费时，需要填写的信息
     * @param productId
     * @return
     */
    BaseResponse<PricingSchemaVO> getPricingSchemaById(Long productId);
}
