package com.wen.smartinsure.model.vo.user;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 已登录用户视图
 *
 * @author a1472
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginUserVO implements Serializable {
    private String access_token;
    private UserVO userVO;
    private static final long serialVersionUID = 1L;
}