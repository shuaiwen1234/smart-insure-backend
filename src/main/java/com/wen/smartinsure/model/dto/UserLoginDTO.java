package com.wen.smartinsure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author a1472
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginDTO {
    /**
     * 用户名或者邮箱
     */
    private String username;
    /**
     * 用户密码
     */
    private String password;
}
