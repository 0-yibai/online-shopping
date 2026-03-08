package com.shopping.service;

import com.shopping.entity.bo.AccountBo;

import javax.naming.AuthenticationException;

public interface RegisterService {
    AccountBo registerAsUser(String email, String passkey) throws AuthenticationException;
    AccountBo registerAsEnterprise(String username, String email, String phone, String password) throws AuthenticationException;
}
