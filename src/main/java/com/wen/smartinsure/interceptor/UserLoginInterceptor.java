package com.wen.smartinsure.interceptor;

import cn.hutool.core.util.StrUtil;
import com.wen.smartinsure.common.ErrorCode;
import com.wen.smartinsure.constant.UserLoginConstant;
import com.wen.smartinsure.exception.BusinessException;
import com.wen.smartinsure.model.vo.user.UserVO;
import com.wen.smartinsure.utils.UserContext;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.concurrent.TimeUnit;

/**
 * @author a1472
 */
@Component
public class UserLoginInterceptor implements HandlerInterceptor {
    @Resource
    private RedisTemplate redisTemplate;
    @Value("${jwt.ttl}")
    private String ttl;

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        UserContext.removeUserVO();
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("access_token");
        if(StrUtil.isBlank(token)){
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR,"用户未登录");
        }
        Object object = redisTemplate.opsForValue().get(UserLoginConstant.USER_LOGIN_PREFIX + token);
        if (object == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR,"用户登录状态过期");
        }
        //刷新存活时间
        UserVO userVO = (UserVO) object;
        redisTemplate.opsForValue().set(UserLoginConstant.USER_LOGIN_PREFIX + token,userVO,Long.valueOf(ttl), TimeUnit.SECONDS);
        UserContext.setUserVO(userVO);
        return true;
    }
}
