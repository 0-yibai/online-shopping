package com.shopping.service.impl;

import com.shopping.entity.Account;
import com.shopping.entity.bo.AccountBo;
import com.shopping.service.AccountService;
import com.shopping.service.OtpService;
import com.shopping.service.RegisterService;
import com.shopping.service.UsernameGenerationService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;

@Service
public class RegisterServiceImpl implements RegisterService {

    @Resource
    AccountService accountService;

    @Resource
    UsernameGenerationService usernameGenerationService;

    @Resource
    OtpService otpService;

    @Override
    public AccountBo registerAsUser(String email, String passkey) throws AuthenticationException {
        if (accountService.isEmailExist(email)) {
            throw new AuthenticationException("email already exist");
        }
        if (!otpService.checkOtp(email, passkey)) {
            throw new AuthenticationException("wrong or expired otp");
        }
        Account account = new Account();
        String username = usernameGenerationService.generateUsername();
        account.setUsername(username);
        account.setEmail(email);
        accountService.save(account);
        return accountService.getBoByEmail(email);
    }

    @Override
    public AccountBo registerAsEnterprise(String username, String email, String phone, String password) throws AuthenticationException {
        if (accountService.isUsernameExist(username) || accountService.isEmailExist(email) || accountService.isPhoneExist(phone)) {
            throw new AuthenticationException("user already exist");
        }
        Account account = new Account();
        account.setUsername(username);
        account.setEmail(email);
        account.setPhone(phone);
        account.setPassword(password);
        accountService.save(account);
        return accountService.getBoByEmail(email);
    }
}
