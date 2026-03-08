package com.shopping.listener;

import com.google.gson.Gson;
import com.shopping.service.AccountService;
import jakarta.annotation.Resource;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AccountListener {

    @Resource
    AccountService accountService;

    @Resource
    Gson gson;

    @RabbitListener(queues = "account")
    public String test(Message message){
        int id = Integer.parseInt(new String(message.getBody()));
        return gson.toJson(accountService.getBoById(id));
    }
}
