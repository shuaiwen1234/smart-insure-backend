package com.wen.smartinsure.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

/**
 * @author a1472
 */
@Deprecated
@Component
@Lazy
public class JWTUtil {
    @Value("${jwt.secret}")
    private  String secret;
    @Value("${jwt.ttl}")
    private long ttl;

    // 真正用于 JWT 签名和验证的密钥对象
    private  SecretKey key;

    // Spring 完成属性注入后执行
    @PostConstruct
    public void init() {

        // 1. 将 Base64 字符串解码为字节数组
        byte[] keyBytes = Base64.getDecoder().decode(secret);

        // 2. 将字节数组转换为 SecretKey
        key = Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * 创建token
     * 这里的jwt不设置载荷 仅仅作为redis的key 信息保存在redis中
     * @return
     */
    public  String generateToken(){
        Date now = new Date();

        String token = Jwts.builder()
                //设置载荷
               // .subject(userId)
                //设置到期时间
                .expiration(new Date(now.getTime()+ttl))
                //设置签发时间
                .issuedAt(now)
                //设置密钥
                .signWith(key, Jwts.SIG.HS256)
                //生成token
                .compact();
        return token;
    }

    @Deprecated
    /**
     * 因为jwt中不设置载荷了 这个方法也没用了
     */
    public  Long parseToken(String token){
        Claims claims = Jwts.parser()
                //设置密钥
                .verifyWith(key)
                .build()
                //解析token
                .parseSignedClaims(token)
                //获取载荷
                .getPayload();

        return Long.valueOf(claims.getSubject());
    }
}
