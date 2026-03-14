package com.shopping.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.gson.Gson;
import com.shopping.entity.Product;
import com.shopping.entity.Shop;
import com.shopping.entity.bo.AccountBo;
import com.shopping.entity.dao.SellDao;
import com.shopping.entity.dao.ShopDao;
import com.shopping.entity.dto.OpenShopDto;
import com.shopping.exception.BusinessException;
import com.shopping.mapper.SellMapper;
import com.shopping.mapper.ShopMapper;
import com.shopping.service.ProductService;
import com.shopping.service.ShopService;
import jakarta.annotation.Resource;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class ShopServiceImpl implements ShopService {

    @Resource
    SellMapper sellMapper;

    @Resource
    ProductService productService;

    @Resource
    ShopMapper shopMapper;

    @Resource
    RabbitTemplate rabbitTemplate;

    @Resource
    Gson gson;

    @Override
    public Shop getShopById(int id) {
        ShopDao shopDao = shopMapper.selectById(id);
        Shop shop = new Shop();
        shop.setId(id);
        shop.setName(shopDao.getName());

        String res = (String) rabbitTemplate.convertSendAndReceive("account.direct",
                "get-account-bo", String.valueOf(shopDao.getOwnerId()));
        AccountBo accountBo = gson.fromJson(res, AccountBo.class);
        shop.setOwner(accountBo);

        QueryWrapper<SellDao> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("shop_id", id);
        List<SellDao> sellDaos = sellMapper.selectList(queryWrapper);
        List<Product> products = sellDaos
                .stream()
                .map(sell -> productService.getProductById(sell.getProductId()))
                .toList();
        shop.setProducts(products);
        return shop;
    }

    @Override
    public List<ShopDao> getShopsByUsername(String username) {
        return shopMapper.getShopsByUsername(username);
    }

    @Override
    public boolean isShopFromOwner(int shopId, String username) {
        return shopMapper.getShopByShopIdAndUsername(shopId, username) != null;
    }

    @Override
    public Shop openShopFromOwner(String shopName, String username) {
        QueryWrapper<ShopDao> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", shopName);
        if (shopMapper.exists(queryWrapper)) {
            throw new BusinessException("shop name exist");
        }

        Random random = new Random();
        int shopId = random.nextInt(100, 10000000);
        while (shopMapper.selectById(shopId) != null) {
            shopId = random.nextInt(100, 10000000);
        }
        shopMapper.addShopWithUsername(shopId, username, shopName);
        ShopDao shopDao = shopMapper.selectById(shopId);
        Shop shop = new Shop();
        shop.setId(shopId);
        shop.setName(shopDao.getName());
        AccountBo accountBo = new AccountBo();
        accountBo.setId(shopDao.getOwnerId());
        accountBo.setUsername(username);
        shop.setOwner(accountBo);
        return shop;
    }
}
