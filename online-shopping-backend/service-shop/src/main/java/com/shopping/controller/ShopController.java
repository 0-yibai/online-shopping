package com.shopping.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.gson.Gson;
import com.shopping.entity.Shop;
import com.shopping.entity.bo.AccountBo;
import com.shopping.entity.vo.Response;
import com.shopping.exception.BusinessException;
import com.shopping.service.ShopService;
import jakarta.annotation.Resource;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ShopController {

    @Resource
    ShopService shopService;

    @GetMapping("/shop/{id}")
    public JsonNode findShopById(@PathVariable int id) throws BusinessException {
        return Response.success(shopService.getShopById(id)).toJson();
    }

    @GetMapping("/shop/all")
    public JsonNode findAllShops() throws BusinessException {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = userDetails.getUsername();
        return Response.success(shopService.getShopsByUsername(username)).toJson();
    }

    @PostMapping("/shop/open")
    public JsonNode openShop(@RequestParam String shopName) throws BusinessException {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = userDetails.getUsername();
        return Response.success(shopService.openShopFromOwner(shopName, username)).toJson();
    }
}
