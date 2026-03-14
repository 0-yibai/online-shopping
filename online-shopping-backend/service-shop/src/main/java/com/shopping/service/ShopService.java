package com.shopping.service;

import com.shopping.entity.Shop;
import com.shopping.entity.dao.ShopDao;
import com.shopping.entity.dto.OpenShopDto;
import com.shopping.exception.BusinessException;

import java.util.List;

public interface ShopService {
    Shop getShopById(int shopId);
    List<ShopDao> getShopsByUsername(String username);
    boolean isShopFromOwner(int shopId, String username);
    Shop openShopFromOwner(String shopName, String username);
}
