package com.shopping.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shopping.entity.dao.ProductSubInstanceHasAttributeDao;

import java.util.List;
import java.util.Map;

public interface ProductSubInstanceHasAttributeService extends IService<ProductSubInstanceHasAttributeDao> {
    void insertInstancesForNewValue(List<List<Integer>> valueIds, List<Integer> instanceIds);
}
