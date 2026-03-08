package com.shopping.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.shopping.bean.CustomUserDetails;
import com.shopping.bean.LoginMethodState;
import com.shopping.entity.Account;
import com.shopping.entity.enums.LoginMethod;
import com.shopping.entity.enums.UsernameType;
import com.shopping.exception.AuthTimeoutException;
import com.shopping.service.AccountService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Resource
    CustomUserDetails customUserDetails;

    @Resource
    AccountService accountService;

    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Resource
    LoginMethodState loginMethodState;

    @Override
    public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        customUserDetails.setUsername(username);
        customUserDetails.setAuthorities(List.of(new SimpleGrantedAuthority("ROLE_USER")));
        customUserDetails.setAccountNonLocked(true);

        LoginMethod loginMethod = loginMethodState.getLoginMethod();

        if (loginMethod == LoginMethod.PASSWORD) {
            return loadUserByPassword(username);
        } else if (loginMethod == LoginMethod.PASSKEY) {
            return loadUserByPasskey(username);
        } else {
            throw new UsernameNotFoundException("login method unknown");
        }
    }

    private CustomUserDetails loadUserByPassword(String username) throws UsernameNotFoundException {
        UsernameType usernameType = customUserDetails.getLoginUsernameType();
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        if (usernameType == UsernameType.USERNAME) {
            queryWrapper.eq("username", username);
        } else if (usernameType == UsernameType.EMAIL) {
            queryWrapper.eq("email", username);
        } else if (usernameType == UsernameType.PHONE) {
            queryWrapper.eq("phone", username);
        }
        try {
            String password = accountService.getOne(queryWrapper).getPassword();
            customUserDetails.setPassword(password);
            return customUserDetails;
        }  catch (Exception e) {
            throw new UsernameNotFoundException(e.getMessage());
        }
    }

    private CustomUserDetails loadUserByPasskey(String email) throws UsernameNotFoundException {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", email);
        try {
            accountService.getOne(queryWrapper);
        } catch (Exception e) {
            throw new UsernameNotFoundException(e.getMessage());
        }
        String passkey = stringRedisTemplate.opsForValue().get(email);
        if (passkey == null) {
            throw new AuthTimeoutException("验证码超时，请重试");
        }
        stringRedisTemplate.delete(email);
        customUserDetails.setPassword(passkey);
        return customUserDetails;
    }
}
