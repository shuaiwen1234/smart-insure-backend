package com.wen.smartinsure.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wen.smartinsure.model.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}
