package com.shopping.utils;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import com.shopping.constants.JwtConstants;
import com.shopping.constants.RedisKeyConstants;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Component;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Component
public class JwtUtils {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private JWKSource<SecurityContext> jwkSource;
    private RSAPublicKey publicKey;

    @PostConstruct
    public void init() {
        KeyPair keyPair = generateRsaKey();
        publicKey = (RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
        RSAKey rsaKey = new RSAKey.Builder(publicKey)
                .privateKey(privateKey)
                .keyID(UUID.randomUUID().toString())
                .build();
        JWKSet jwkSet = new JWKSet(rsaKey);
        jwkSource = new ImmutableJWKSet<>(jwkSet);

        byte[] encodedKey = publicKey.getEncoded();
        String keyString = Base64.getEncoder().encodeToString(encodedKey);
        String redisKey = RedisKeyConstants.JWK_PUBLIC_KEY_REDIS;
        stringRedisTemplate.opsForValue().set(redisKey, keyString);
    }

    public Jwt createJwt(String username) {
        JwtEncoder jwtEncoder = new NimbusJwtEncoder(jwkSource);
        String issuer = JwtConstants.ISSUER;
        List<String> audience = JwtConstants.AUDIENCE;
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .issuer(issuer)
                .subject(username)
                .audience(audience)
                .expiresAt(Instant.now().plusSeconds(60 * 5))
                .notBefore(Instant.now())
                .issuedAt(Instant.now())
                .id(UUID.randomUUID().toString())
                .build();
        JwtEncoderParameters params = JwtEncoderParameters.from(jwtClaimsSet);
        return jwtEncoder.encode(params);
    }

    public Jwt parseJwt(String jwt) {
        JwtDecoder jwtDecoder = NimbusJwtDecoder.withPublicKey(publicKey).build();
        return jwtDecoder.decode(jwt);
    }

    private KeyPair generateRsaKey() {
        KeyPair keyPair;
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            keyPair = keyPairGenerator.generateKeyPair();
        }
        catch (Exception ex) {
            throw new IllegalStateException(ex);
        }
        return keyPair;
    }
}
