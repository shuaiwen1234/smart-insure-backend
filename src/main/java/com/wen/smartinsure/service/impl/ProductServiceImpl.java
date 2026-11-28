package com.wen.smartinsure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.mapper.ProductMapper;
import com.wen.smartinsure.mapper.ProductPricingSchemasMapper;
import com.wen.smartinsure.model.dto.InsuranceProductQueryDTO;
import com.wen.smartinsure.model.entity.Product;
import com.wen.smartinsure.model.entity.ProductPricingSchemas;
import com.wen.smartinsure.model.vo.productPricingSchemas.PricingFormSchemaVO;
import com.wen.smartinsure.model.vo.productPricingSchemas.PricingSchemaVO;
import com.wen.smartinsure.model.vo.product.ProductVO;
import com.wen.smartinsure.service.ProductService;
import com.wen.smartinsure.utils.ResultUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {
    @Resource
    private ProductMapper productMapper;
    @Resource
    private ProductPricingSchemasMapper  productPricingSchemasMapper;


    @Override
    public BaseResponse<List<ProductVO>> getProducts(String category,Integer pageNo,Integer pageSize) {
        Page<Product> page = new Page<Product>(pageNo,pageSize);
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        if(StrUtil.isNotBlank(category)){
            wrapper.eq(Product::getCategory,category);
        }

        List<Product> products = productMapper.selectPage(page,wrapper).getRecords();
        //将查询到的Product类转换为VO再返回给前端
        List<ProductVO> list = products.stream().map(product -> BeanUtil.copyProperties(product, ProductVO.class)).collect(Collectors.toList());
        return ResultUtil.success(list);
    }

    @Override
    public BaseResponse<List<ProductVO>> getCandidates(InsuranceProductQueryDTO dto) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Product::getCategory, dto.getCategories());
        wrapper.le(Product::getMinPremium, dto.getPremium_min());
        List<Product> products = productMapper.selectList(wrapper);

        List<ProductVO> productVOs = products.stream().map(product -> BeanUtil.copyProperties(product, ProductVO.class)).collect(Collectors.toList());
        //TODO 这里只进行了初步的筛选 之后需要把这个结果交给Agent 让Agent再分别从每一类保险中挑选出推荐的几个
        return null;
    }

    @Override
    public BaseResponse<ProductVO> getProductById(Long productId) {
        Product product = productMapper.selectById(productId);
        if(product == null){
            return ResultUtil.error(ErrorCode.NOT_FOUND_ERROR,"请求数据不存在");
        }
        ProductVO vo =BeanUtil.copyProperties(product,ProductVO.class);
        return ResultUtil.success(vo);
    }

    @Override
    public BaseResponse<PricingSchemaVO> getPricingSchemaById(Long productId) {
        LambdaQueryWrapper<ProductPricingSchemas> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductPricingSchemas::getProductId,productId);
        ProductPricingSchemas schema = productPricingSchemasMapper.selectOne(wrapper);
        log.info("当前获取到的结构为: {}",schema);
        if(schema == null){
            return ResultUtil.error(ErrorCode.NOT_FOUND_ERROR,"Pricing schema not found");
        }
        PricingSchemaVO vo = BeanUtil.copyProperties(schema, PricingSchemaVO.class);
        PricingFormSchemaVO bean = JSONUtil.toBean(schema.getSchemaJson(), PricingFormSchemaVO.class);
        vo.setSchema(bean);

        return ResultUtil.success(vo);
    }
}
