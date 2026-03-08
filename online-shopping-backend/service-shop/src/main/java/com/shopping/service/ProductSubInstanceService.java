package com.shopping.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shopping.entity.dao.ProductSubInstanceDao;

import java.util.List;
import java.util.Map;

public interface ProductSubInstanceService extends IService<ProductSubInstanceDao> {
    List<Integer> insertBatchByProductId(int productId, int count);
    List<Integer> insertBatchByProductId(int productId, Map<Integer, Integer> valueCounts);
}
