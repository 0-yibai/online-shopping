package com.shopping.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.shopping.entity.Account;
import com.shopping.entity.bo.AccountBo;
import com.shopping.exception.AuthTimeoutException;
import com.shopping.service.AccountService;
import com.shopping.service.PasswordResetService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.util.concurrent.TimeUnit;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {

    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Resource
    AccountService accountService;

    @Override
    public void getResetPermission(String email, String passkey, String sessionId) throws AuthenticationException {
        if (!accountService.isEmailExist(email)) {
            throw new UsernameNotFoundException(email);
        }
        String stored = stringRedisTemplate.opsForValue().get(email);
        stringRedisTemplate.delete(email);
        if (stored == null) {
            throw new AuthTimeoutException("otp timeout");
        }
        if (!stored.equals(passkey)) {
            throw new AuthenticationException("wrong otp");
        }
        stringRedisTemplate.opsForValue().set(sessionId + ":" + email, "verified");
        stringRedisTemplate.expire(email, 5, TimeUnit.MINUTES);
    }

    @Override
    public AccountBo resetPassword(String email, String password, String sessionId) throws AuthenticationException {
//        String stored = stringRedisTemplate.opsForValue().get(sessionId + ":" + email);
//        if (stored == null) {
//            throw new AuthenticationException("unauthorized");
//        }
//        stringRedisTemplate.delete(stored);
//        if (!stored.equals("verified")) {
//            throw new AuthenticationException("unauthorized");
//        }
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", email);
        Account account = accountService.getOne(queryWrapper);
        if (account == null) throw new UsernameNotFoundException("email not found");
        account.setPassword("{noop}" + password);
        accountService.updateById(account);
        return accountService.getBoById(account.getId());
    }
}
