package com.wen.smartinsure.controller;

import cn.hutool.core.util.StrUtil;
import com.wen.smartinsure.common.BaseResponse;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.utils.ResultUtil;
import com.wen.smartinsure.model.dto.UserLoginDTO;
import com.wen.smartinsure.model.vo.LoginUserVO;
import com.wen.smartinsure.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
/**
 * @author a1472
 */
@SuppressWarnings("unchecked")
@RestController
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/api/auth/login")
    public BaseResponse<LoginUserVO> userLogin(@RequestBody UserLoginDTO userLoginDTO) {
        if(userLoginDTO==null||StrUtil.isBlank(userLoginDTO.getUsername())||StrUtil.isBlank(userLoginDTO.getPassword())) {
            return ResultUtil.error(ErrorCode.PARAMS_ERROR,"登录信息不完整");
        }
        return userService.login(userLoginDTO);
    }
}
