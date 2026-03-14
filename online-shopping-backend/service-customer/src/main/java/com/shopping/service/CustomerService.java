package com.shopping.service;

import com.shopping.entity.dao.ProductDao;

import java.util.List;

public interface CustomerService {
    List<ProductDao> searchProductsByKeyword(String keyword);
}
