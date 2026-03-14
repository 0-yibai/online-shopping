package com.shopping.service.impl;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.shopping.entity.dao.ProductDao;
import com.shopping.exception.BusinessException;
import com.shopping.service.CustomerService;
import jakarta.annotation.Resource;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Resource
    RabbitTemplate rabbitTemplate;

    @Resource
    Gson gson;

    @Override
    public List<ProductDao> searchProductsByKeyword(String keyword) {
        Object resp = rabbitTemplate.convertSendAndReceive("browse.direct",
                "search-product", keyword);
        if (resp == null) throw new BusinessException("browse queue received null");
        return gson.fromJson(resp.toString(), new TypeToken<ArrayList<ProductDao>>(){}.getType());
    }
}
