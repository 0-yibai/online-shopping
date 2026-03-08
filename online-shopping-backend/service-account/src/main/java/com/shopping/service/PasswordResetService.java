package com.shopping.service;

import com.shopping.entity.bo.AccountBo;

import javax.naming.AuthenticationException;

public interface PasswordResetService {
    void getResetPermission(String email, String passkey, String sessionId) throws AuthenticationException;
    AccountBo resetPassword(String email, String password, String sessionId) throws AuthenticationException;
}
