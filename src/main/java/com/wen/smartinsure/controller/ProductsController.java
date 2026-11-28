package com.wen.smartinsure.controller;

import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.exception.BusinessException;
import com.wen.smartinsure.model.dto.InsuranceProductQueryDTO;
import com.wen.smartinsure.model.vo.productPricingSchemas.PricingSchemaVO;
import com.wen.smartinsure.model.vo.product.ProductVO;
import com.wen.smartinsure.service.ProductService;
import com.wen.smartinsure.utils.ResultUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author a1472
 */
@RestController
@Slf4j
public class ProductsController {

    @Resource
    private ProductService productService;

    /**
     * 查询产品列表
     * @param category
     * @param pageNo
     * @param pageSize
     * @return
     */
    @GetMapping("/products")
    public BaseResponse<List<ProductVO>> getProducts(@RequestParam(value = "category",required = false)String category,
                                                     @RequestParam(value = "page_no",required = false,defaultValue = "1")Integer pageNo,
                                                     @RequestParam(value = "page_size",required = false,defaultValue = "10")Integer pageSize){
        return productService.getProducts(category,pageNo,pageSize);
    }

    /**
     * 查询推荐的产品列表
     * @param dto
     * @return
     */
    //TODO 这里后期需要使用agent进行改进
    @GetMapping("/products/candidates")
    public BaseResponse<List<ProductVO>> getCandidates(InsuranceProductQueryDTO dto){
        if(dto.getCategories()==null||dto.getCategories().size()==0){
            throw new BusinessException(ErrorCode.PARAMS_ERROR,"请至少选择一种保险");
        }
        if(dto.getPremium_min()==null){
            dto.setPremium_min(new BigDecimal("100000000"));
        }
        if(dto.getPremium_min().compareTo(BigDecimal.ZERO)<=0){
            throw new BusinessException(ErrorCode.PARAMS_ERROR,"当前选择的金额非法");
        }
        return productService.getCandidates(dto);
    }

    /**
     * 根据产品的id查询产品详情
     * @param productId
     * @return
     */
    @GetMapping("products/{product_id}")
    public BaseResponse<ProductVO> getProductById(@PathVariable(value = "product_id") Long productId){
        if(productId==null||productId<0){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR);
        }
        return productService.getProductById(productId);
    }

    /**
     * 这个接口的作用是获取当用户想计算某款保险的保费时，需要填写的信息
     * @param productId
     * @return
     */
    @GetMapping("/products/{product_id}/pricing-schema")
    public BaseResponse<PricingSchemaVO> getPricingSchemaById(@PathVariable(value = "product_id") Long productId){
        if(productId==null||productId<0){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR);
        }
        return productService.getPricingSchemaById(productId);

    }
}
