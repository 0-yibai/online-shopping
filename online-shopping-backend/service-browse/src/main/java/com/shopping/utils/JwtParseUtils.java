package com.shopping.utils;

import com.shopping.constants.RedisKeyConstants;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.stereotype.Component;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Slf4j
@Component
public class JwtParseUtils {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private RSAPublicKey publicKey;

    @PostConstruct
    public void init() {
        RSAPublicKey publicKey1;
        String keyString = stringRedisTemplate.opsForValue().get(RedisKeyConstants.JWK_PUBLIC_KEY_REDIS);

        byte[] decodedKey = Base64.getDecoder().decode(keyString);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedKey);
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            publicKey1 = (RSAPublicKey) keyFactory.generatePublic(keySpec);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            publicKey1 = null;
            log.error(e.getMessage(), e);
        }
        publicKey = publicKey1;
    }

    public Jwt parseJwt(String jwt) {
        JwtDecoder jwtDecoder = NimbusJwtDecoder.withPublicKey(publicKey).build();
        return jwtDecoder.decode(jwt);
    }
}
