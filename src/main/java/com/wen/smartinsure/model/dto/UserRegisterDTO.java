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
public class UserRegisterDTO {
    /**
     * 用户名
     */
    private String username;
    /**
     * 用户邮箱(只包含@就可以)
     */
    private String email;
    /**
     * 用户密码(未加密)
     */
    private String password;
}
