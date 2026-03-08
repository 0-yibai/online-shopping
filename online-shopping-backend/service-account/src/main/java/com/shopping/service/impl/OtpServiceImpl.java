package com.shopping.service.impl;

import com.shopping.service.OtpService;
import jakarta.annotation.Resource;
import lombok.NonNull;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class OtpServiceImpl implements OtpService {

    @Resource
    JavaMailSender javaMailSender;

    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Override
    public String generateOtp() {
        Random random = new Random();
        return String.valueOf(random.nextInt(100000,1000000));
    }

    @Override
    public void saveOtp(String email, String otp) {
        stringRedisTemplate.opsForValue().set(email, "{noop}" + otp);
        stringRedisTemplate.expire(email, 180, TimeUnit.SECONDS);
    }

    @Override
    public void sendOtpTo(String email) {
        String otp = generateOtp();
        saveOtp(email, otp);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setSubject("【网购测试】验证码（3分钟内有效）");
        message.setText("您的验证码是：" + otp + "，3分钟内有效，请勿透露给他人。");
        message.setTo(email);
        message.setFrom("yyb200ok@163.com");
        javaMailSender.send(message);
    }

    @Override
    public boolean checkOtp(String email, @NonNull String otp) {
        String stored = stringRedisTemplate.opsForValue().get(email);
        String encoded = "{noop}" + otp;
        stringRedisTemplate.delete(email);
        return encoded.equals(stored);
    }
}
