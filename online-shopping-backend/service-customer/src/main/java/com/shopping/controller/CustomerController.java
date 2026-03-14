package com.shopping.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.shopping.entity.vo.Response;
import com.shopping.service.CustomerService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {
    @Resource
    private CustomerService browseService;

    @GetMapping("/search")
    public JsonNode searchProductsByKeyword(@RequestParam String keyword) {
        return Response.success(browseService.searchProductsByKeyword(keyword)).toJson();
    }
}
