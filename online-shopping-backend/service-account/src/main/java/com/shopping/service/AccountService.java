package com.shopping.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shopping.entity.Account;
import com.shopping.entity.Shop;
import com.shopping.entity.bo.AccountBo;

public interface AccountService extends IService<Account> {
    boolean isUsernameExist(String username);
    boolean isEmailExist(String email);
    boolean isPhoneExist(String phone);
    AccountBo getBoById(int id);
    AccountBo getBoByEmail(String email);
    AccountBo getBoByAutoType(String username);
    Shop openShop(int AccountId, String shopName);
}
