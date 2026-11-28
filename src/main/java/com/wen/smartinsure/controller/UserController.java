package com.wen.smartinsure.controller;

import cn.hutool.core.util.StrUtil;
import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.model.dto.UserRegisterDTO;
import com.wen.smartinsure.model.vo.UserRegisterVO;
import com.wen.smartinsure.model.vo.UserVO;
import com.wen.smartinsure.utils.ResultUtil;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.vo.LoginUserVO;
import com.wen.smartinsure.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * @author a1472
 */
@SuppressWarnings("unchecked")
@RestController
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }

    /**
     * 用户登录
     * @param userLoginDTO
     * @return
     */
    @PostMapping("/auth/login")
    public BaseResponse<LoginUserVO> userLogin(@RequestBody UserLoginDTO userLoginDTO) {
        if(userLoginDTO==null||StrUtil.isBlank(userLoginDTO.getUsername())||StrUtil.isBlank(userLoginDTO.getPassword())) {
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"登录信息不完整");
        }
        return userService.login(userLoginDTO);
    }

    /**
     * 用户注册
     * @param userRegisterDTO
     * @return
     */
    @PostMapping("/auth/register")
    public BaseResponse<UserRegisterVO> userRegister(@RequestBody UserRegisterDTO userRegisterDTO){
        if(userRegisterDTO == null){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"登录信息不完整");
        }
        return userService.userRegister(userRegisterDTO);
    }

    /**
     * 用户登出
     * @return
     */
    @PostMapping("/auth/logout")
    public BaseResponse<String> logout(HttpServletRequest request){
        String access_token = request.getHeader("access_token");
        if(StrUtil.isBlank(access_token)){
            return ResultUtil.error(ErrorCode.PARAMS_ERROR);
        }
        return userService.logout(access_token);
    }



}
