package com.shopping.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.gson.Gson;
import com.shopping.entity.Account;
import com.shopping.entity.Shop;
import com.shopping.entity.bo.AccountBo;
import com.shopping.entity.dto.OpenShopDto;
import com.shopping.entity.enums.UsernameType;
import com.shopping.exception.BusinessException;
import com.shopping.mapper.AccountMapper;
import com.shopping.service.AccountService;
import com.shopping.service.UsernameTypeService;
import jakarta.annotation.Resource;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl extends ServiceImpl<AccountMapper, Account> implements AccountService {

    @Resource
    RabbitTemplate rabbitTemplate;

    @Resource
    Gson gson;

    @Resource
    UsernameTypeService usernameTypeService;

    @Override
    public boolean isUsernameExist(String username) {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        Account account = getOne(queryWrapper);
        return account != null;
    }

    @Override
    public boolean isEmailExist(String email) {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", email);
        Account account = getOne(queryWrapper);
        return account != null;
    }

    @Override
    public boolean isPhoneExist(String phone) {
        QueryWrapper<Account> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);
        Account account = getOne(queryWrapper);
        return account != null;
    }

    @Override
    public AccountBo getBoById(int id) {
        Account account = getById(id);
        AccountBo accountBo = new AccountBo();
        accountBo.setId(account.getId());
        accountBo.setUsername(account.getUsername());
        return accountBo;
    }

    @Override
    public AccountBo getBoByEmail(String email) {
        Account account = getOne(new QueryWrapper<Account>().eq("email", email));
        AccountBo accountBo = new AccountBo();
        accountBo.setId(account.getId());
        accountBo.setUsername(account.getUsername());
        return accountBo;
    }

    @Override
    public AccountBo getBoByAutoType(String username) {
        UsernameType type = usernameTypeService.getDistinguishedType(username);
        Account account;
        if (type == UsernameType.USERNAME) {
            account = getOne(new QueryWrapper<Account>().eq("username", username));
        } else if (type == UsernameType.EMAIL) {
            account = getOne(new QueryWrapper<Account>().eq("email", username));
        }  else if (type == UsernameType.PHONE) {
            account = getOne(new QueryWrapper<Account>().eq("phone", username));
        } else {
            throw new BusinessException("cannot distinguish username type");
        }
        AccountBo accountBo = new AccountBo();
        accountBo.setId(account.getId());
        accountBo.setUsername(account.getUsername());
        return accountBo;
    }

    @Override
    public Shop openShop(int AccountId, String shopName) {
        OpenShopDto openShopDto = new OpenShopDto();
        openShopDto.setAccountBo(getBoById(AccountId));
        openShopDto.setShopName(shopName);
        String json = gson.toJson(openShopDto);

        String res = (String) rabbitTemplate.convertSendAndReceive("new-shop.direct",
                "open-new-shop", json);
        if (res == null) {
            throw new BusinessException("mq timeout");
        }
        if (res.equals("shop name exist")) {
            throw new BusinessException("shop name exist");
        }
        return gson.fromJson(res, Shop.class);
    }
}
