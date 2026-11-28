package com.wen.smartinsure.utils;

import com.wen.smartinsure.model.vo.user.UserVO;

/**
 * @author a1472
 */
public class UserContext {

    public static ThreadLocal<UserVO> threadLocal = new ThreadLocal<UserVO>();

    public static void setUserVO(UserVO userVO) {
        threadLocal.set(userVO);
    }

    public static UserVO getUserVO() {
        return threadLocal.get();
    }

    public static void removeUserVO() {
        threadLocal.remove();
    }
}
