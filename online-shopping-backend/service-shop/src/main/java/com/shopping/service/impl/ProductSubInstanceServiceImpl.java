package com.shopping.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shopping.entity.dao.ProductSubInstanceDao;
import com.shopping.mapper.ProductSubInstanceMapper;
import com.shopping.service.ProductSubInstanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class ProductSubInstanceServiceImpl extends ServiceImpl<ProductSubInstanceMapper, ProductSubInstanceDao> implements ProductSubInstanceService {

    @Transactional
    @Override
    public List<Integer> insertBatchByProductId(int productId, int count) {
        Random random = new Random();
        List<Integer> ids = new ArrayList<>();
        List<ProductSubInstanceDao> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int id = random.nextInt(100, 1000000000);
            while (getById(id) != null) {
                id = random.nextInt(100, 1000000000);
            }
            ids.add(id);

            ProductSubInstanceDao productSubInstanceDao = new ProductSubInstanceDao();
            productSubInstanceDao.setId(id);
            productSubInstanceDao.setProductId(productId);
            productSubInstanceDao.setPrice(0.00);
            productSubInstanceDao.setQuantityInStock(0);
            productSubInstanceDao.setIsOnSale(0);
            list.add(productSubInstanceDao);
        }
        saveBatch(list);
        return ids;
    }

    @Transactional
    @Override
    public List<Integer> insertBatchByProductId(int productId, Map<Integer, Integer> valueCounts) {
        int total = 1;
        for (int i : valueCounts.values()) {
            total *= i;
        }
        return insertBatchByProductId(productId, total);
    }
}
