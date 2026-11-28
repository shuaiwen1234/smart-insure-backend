package com.wen.smartinsure.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.entity.User;
import com.wen.smartinsure.service.UserService;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author a1472
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    /**
     * 判断用户名是否已存在
     * @param username
     * @return
     */
    public Boolean existsByUsername(@Param("username")String username);
    /**
     * 判断邮箱是否已存在
     * @param email
     * @return
     */
    public Boolean existsByEmail(@Param("email")String email);
}
