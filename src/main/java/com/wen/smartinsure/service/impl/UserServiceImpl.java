package com.wen.smartinsure.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.utils.JWTUtil;
import com.wen.smartinsure.utils.ResultUtil;
import com.wen.smartinsure.mapper.UserMapper;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.entity.User;
import com.wen.smartinsure.model.vo.LoginUserVO;
import com.wen.smartinsure.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author a1472
 */
@SuppressWarnings("all")
@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private PasswordEncoder passwordEncoder;
    @Resource
    private RedisTemplate<String,Object> redisTemplate;
    @Value("${jwt.ttl}")
    private String ttl;


    @Override
    public BaseResponse<LoginUserVO> login(UserLoginDTO userLoginDTO) {
        String username = userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<User>();
        wrapper.eq(User::getUserName, username);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"该用户名不存在");
        }
        //进行密码的校验
        boolean matches = passwordEncoder.matches(password, user.getUserPassword());
        if(!matches){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"密码错误");
        }

        String token = JWTUtil.generateToken(user.getId().toString());
        User loginUser = new User();
        loginUser.setUserName(username);
        loginUser.setId(user.getId());
        loginUser.setEmail(user.getEmail());
        loginUser.setDisplayName(user.getDisplayName());
        LoginUserVO vo = new LoginUserVO();
        vo.setUser(loginUser);
        vo.setAccessToken(token);

        redisTemplate.opsForValue().set(token,loginUser,Long.valueOf(ttl));
        return ResultUtil.success(vo);
    }
}
