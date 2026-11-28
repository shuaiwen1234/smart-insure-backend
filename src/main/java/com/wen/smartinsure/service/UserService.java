package com.wen.smartinsure.service;

import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.vo.LoginUserVO;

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
}
