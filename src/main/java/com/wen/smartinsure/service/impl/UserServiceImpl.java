package com.wen.smartinsure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.constant.UserLoginConstant;
import com.wen.smartinsure.mapper.UserMapper;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.dto.UserRegisterDTO;
import com.wen.smartinsure.model.entity.User;
import com.wen.smartinsure.model.vo.user.LoginUserVO;
import com.wen.smartinsure.model.vo.user.UserRegisterVO;
import com.wen.smartinsure.model.vo.user.UserVO;
import com.wen.smartinsure.service.UserService;
import com.wen.smartinsure.utils.ResultUtil;
import com.wen.smartinsure.utils.TokenUtil;
import com.wen.smartinsure.utils.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @author a1472
 */
@SuppressWarnings("all")
@Service
@Slf4j
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private PasswordEncoder passwordEncoder;
    @Resource
    private RedisTemplate<String,Object> redisTemplate;
    @Value("${jwt.ttl}")
    private String ttl;
    @Resource
    private TokenUtil tokenUtil;


    @Override
    public BaseResponse<LoginUserVO> login(UserLoginDTO userLoginDTO) {
        String username = userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<User>();
        wrapper.eq(User::getUserName, username);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"该用户不存在");
        }
        //进行密码的校验
        boolean matches = passwordEncoder.matches(password, user.getPasswordHash());
        if(!matches){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"密码错误");
        }

        String token = tokenUtil.generateToken();
        UserVO userVO = new UserVO();
        userVO.setUserName(username);
        userVO.setId(user.getId());
        userVO.setEmail(user.getEmail());
        userVO.setDisplayName(user.getDisplayName());
        userVO.setAccess_token(token);
        LoginUserVO vo = new LoginUserVO();
        vo.setUserVO(userVO);
        vo.setAccess_token(token);

        redisTemplate.opsForValue().set(UserLoginConstant.USER_LOGIN_PREFIX+token,userVO,Long.valueOf(ttl),TimeUnit.SECONDS);
        return ResultUtil.success(vo);
    }

    @Override
    public BaseResponse<UserRegisterVO> userRegister(UserRegisterDTO userRegisterDTO) {
        if(StrUtil.isBlank(userRegisterDTO.getUsername())||StrUtil.isBlank(userRegisterDTO.getPassword())||StrUtil.isBlank(userRegisterDTO.getEmail())){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"非法输入");
        }
        //对邮箱进行校验
        if(!userRegisterDTO.getEmail().contains("@")){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"邮箱格式非法");
        }
        //检查用户名和邮箱是否已存在
        Boolean isUserNameExist = userMapper.existsByUsername(userRegisterDTO.getUsername());
        if(isUserNameExist){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"该用户名已存在");
        }
        Boolean isEmailExist = userMapper.existsByEmail(userRegisterDTO.getEmail());
        if(isEmailExist){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"该邮箱已存在");
        }

        //对用户输入的密码进行加密
        String encryptedPassword =  passwordEncoder.encode(userRegisterDTO.getPassword());
        //组装用户信息 准备插入数据库
        User user = new User();
        user.setUserName(userRegisterDTO.getUsername());
        user.setEmail(userRegisterDTO.getEmail());
        user.setPasswordHash(encryptedPassword);
        //TODO 这里的展示名称默认设置为student 后期有需要可以更改
        user.setDisplayName("student");

        userMapper.insert(user);

        //组装返回给前端的数据
        UserRegisterVO vo = new UserRegisterVO();
        String accessToken = tokenUtil.generateToken();
        UserVO loginUserVO = BeanUtil.copyProperties(user, UserVO.class);
        loginUserVO.setAccess_token(accessToken);

        redisTemplate.opsForValue().set(UserLoginConstant.USER_LOGIN_PREFIX+accessToken,loginUserVO,Long.valueOf(ttl), TimeUnit.SECONDS);
        vo.setAccess_token(accessToken);
        vo.setUserVO(loginUserVO);

        return  ResultUtil.success(vo);
    }

    @Override
    public BaseResponse<String> logout(String access_token) {
        redisTemplate.delete(UserLoginConstant.USER_LOGIN_PREFIX+access_token);
        UserContext.removeUserVO();
        return ResultUtil.success("登出成功");

    }
}
