package com.wen.smartinsure.service;

import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.dto.UserRegisterDTO;
import com.wen.smartinsure.model.vo.LoginUserVO;
import com.wen.smartinsure.model.vo.UserRegisterVO;
import com.wen.smartinsure.model.vo.UserVO;

/**
 * @author a1472
 */
public interface UserService {
    /**
     * 用户登录
     * @param userLoginDTO
     * @return
     */
    BaseResponse<LoginUserVO> login(UserLoginDTO userLoginDTO);

    /**
     * 用户注册
     * @param userRegisterDTO
     * @return
     */
    BaseResponse<UserRegisterVO> userRegister(UserRegisterDTO userRegisterDTO);

    /**
     * 用户登出
     * @return
     */
    BaseResponse<String> logout(String access_token);
}
