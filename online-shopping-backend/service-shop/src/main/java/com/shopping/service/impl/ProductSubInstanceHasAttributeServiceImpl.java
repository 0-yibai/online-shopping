package com.shopping.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shopping.entity.dao.ProductSubInstanceHasAttributeDao;
import com.shopping.mapper.ProductSubInstanceHasAttributeMapper;
import com.shopping.service.ProductSubInstanceHasAttributeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
public class ProductSubInstanceHasAttributeServiceImpl extends ServiceImpl<ProductSubInstanceHasAttributeMapper, ProductSubInstanceHasAttributeDao> implements ProductSubInstanceHasAttributeService {

    @Resource
    ProductSubInstanceHasAttributeMapper productSubInstanceHasAttributeMapper;

    @Override
    public void insertInstancesForNewValue(List<List<Integer>> valueIds, List<Integer> instanceIds) {
        for (List<Integer> group : valueIds) {
            Iterator<Integer> valueIter = group.iterator();
            Iterator<Integer> instanceIter = instanceIds.iterator();
            while (instanceIter.hasNext()) {
                if (valueIter.hasNext()) {
                    productSubInstanceHasAttributeMapper.insertAutoId(valueIter.next(), instanceIter.next());
                } else {
                    valueIter = group.iterator();
                }
            }
        }
    }
}
