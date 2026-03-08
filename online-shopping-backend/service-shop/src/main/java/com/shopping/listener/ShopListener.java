package com.shopping.listener;

import com.google.gson.Gson;
import com.shopping.entity.Shop;
import com.shopping.entity.dao.ProductDao;
import com.shopping.entity.dto.OpenShopDto;
import com.shopping.exception.BusinessException;
import com.shopping.service.ProductService;
import com.shopping.service.ShopService;
import jakarta.annotation.Resource;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShopListener {
    @Resource
    ShopService shopService;

    @Resource
    Gson gson;

    @Resource
    private ProductService productService;

    @RabbitListener(queues = "new-shop")
    public String test(Message message){
        OpenShopDto dto = gson.fromJson(new String(message.getBody()), OpenShopDto.class);
        try {
            Shop shop = shopService.openShop(dto);
            return gson.toJson(shop);
        } catch (BusinessException e) {
            return "shop name exist";
        }
    }

    @RabbitListener(queues = "search-product")
    public String searchProductsByKeyword(String keyword) {
        return gson.toJson(productService.searchProductsByKeyword(keyword));
    }
}
