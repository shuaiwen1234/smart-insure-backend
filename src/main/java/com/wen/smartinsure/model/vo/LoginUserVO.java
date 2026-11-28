package com.wen.smartinsure.model.vo;

import java.io.Serializable;
import java.util.Date;

import com.wen.smartinsure.model.entity.User;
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