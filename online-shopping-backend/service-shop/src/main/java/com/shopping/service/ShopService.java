package com.shopping.service;

import com.shopping.entity.Shop;
import com.shopping.entity.dao.ShopDao;
import com.shopping.entity.dto.OpenShopDto;
import com.shopping.exception.BusinessException;

import java.util.List;

public interface ShopService {
    Shop getShopById(int shopId);
    Shop openShop(OpenShopDto openShopDto) throws BusinessException;
    List<ShopDao> getShopsByUsername(String username);
    boolean isShopFromOwner(int shopId, String username);
}
