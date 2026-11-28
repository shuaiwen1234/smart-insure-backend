package com.wen.smartinsure.model.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author a1472
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterVO {
    private String access_token;
    private UserVO userVO;
}
