package com.wen.smartinsure.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.entity.User;
import com.wen.smartinsure.service.UserService;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author a1472
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
