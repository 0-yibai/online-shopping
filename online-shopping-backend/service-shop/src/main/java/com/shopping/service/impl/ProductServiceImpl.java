package com.shopping.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shopping.entity.Product;
import com.shopping.entity.ProductSubAttributeValue;
import com.shopping.entity.ProductSubInstance;
import com.shopping.entity.dao.*;
import com.shopping.mapper.*;
import com.shopping.service.ProductService;
import com.shopping.service.ProductSubInstanceHasAttributeService;
import com.shopping.service.ProductSubInstanceService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, ProductDao> implements ProductService {

    @Resource
    ProductSubAttributeKeyMapper productSubAttributeKeyMapper;

    @Resource
    ProductSubInstanceMapper productSubInstanceMapper;

    @Resource
    ProductSubInstanceHasAttributeMapper productSubInstanceHasAttributeMapper;

    @Resource
    ProductSubAttributeValueMapper productSubAttributeValueMapper;

    @Resource
    ProductSubInstanceService productSubInstanceService;

    @Resource
    ProductSubInstanceHasAttributeService productSubInstanceHasAttributeService;

    @Resource
    ProductMapper productMapper;

    @Resource
    SellMapper sellMapper;

    @Override
    public Product getProductById(int id) {
        ProductDao productDao = getById(id);
        Product product = new Product();
        product.setId(id);
        product.setName(productDao.getName());
        product.setDisplayName(productDao.getDisplayName());
        product.setOnSale(productDao.getIsOnSale() == 1);

        QueryWrapper<ProductSubAttributeKeyDao> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("product_id", id);
        List<ProductSubAttributeKeyDao> keys = productSubAttributeKeyMapper.selectList(queryWrapper1);
        List<String> keyNames = keys.stream().map(ProductSubAttributeKeyDao::getName).toList();
        product.setSubClasses(keyNames);

        product.setModels(getModelsByProductId(id));
        return product;
    }

    @Override
    public List<ProductSubInstance> getModelsByProductId(int productId) {
        QueryWrapper<ProductSubInstanceDao> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("product_id", productId);
        List<ProductSubInstanceDao> daos = productSubInstanceMapper.selectList(queryWrapper1);
        List<ProductSubInstance> instances = new ArrayList<>();
        for (ProductSubInstanceDao dao : daos) {
            ProductSubInstance instance = new ProductSubInstance();
            instance.setId(dao.getId());
            instance.setPrice(dao.getPrice());
            instance.setQuantityInStock(dao.getQuantityInStock());
            instance.setOnSale(dao.getIsOnSale() == 1);

            List<Integer> attributeIds = productSubInstanceHasAttributeMapper
                    .selectAttributeIdsByInstanceId(dao.getId());
            List<ProductSubAttributeValue> attributes = attributeIds
                    .stream()
                    .map(productSubAttributeValueMapper::selectAttributeById)
                    .toList();
            instance.setTags(attributes);
            instances.add(instance);
        }
        return instances;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public int createProductInShop(String productName, int shopId) {
        Random random = new Random();
        int productId = random.nextInt(100, 10000000);
        while (productMapper.selectById(productId) != null) {
            productId = random.nextInt(100, 10000000);
        }
        ProductDao productDao = new ProductDao();
        productDao.setId(productId);
        productDao.setName(productName);
        productDao.setDisplayName(productName);
        productDao.setIsOnSale(0);
        productMapper.insert(productDao);

        SellDao sellDao = new SellDao();
        sellDao.setShopId(shopId);
        sellDao.setProductId(productId);
        sellMapper.insert(sellDao);
        return productId;
    }

    @Override
    public boolean isProductFromOwner(int productId, String username) {
        return productMapper.selectProductByIdAndUsername(productId, username) != null;
    }

    @Override
    public void addNewProductSubAttributeValue(int productId, String newGroupName) {
        ProductSubAttributeKeyDao productSubAttributeKeyDao = new ProductSubAttributeKeyDao();
        productSubAttributeKeyDao.setProductId(productId);
        productSubAttributeKeyDao.setName(newGroupName);
        productSubAttributeKeyMapper.insert(productSubAttributeKeyDao);
    }

    @Override
    public void updateProductSubAttributeValue(int productId, String oldValue, String newValue) {
        productSubAttributeKeyMapper.updateName(productId, oldValue, newValue);
    }

    @Override
    public void appendProductSubInstances(int productId, String attribute, String newValue) {
        int keyId = productSubAttributeKeyMapper.getId(productId, attribute);
        Random random = new Random();
        int valueId = random.nextInt(100, 10000000);
        while (productSubAttributeValueMapper.selectById(valueId) != null) {
            valueId = random.nextInt(100, 10000000);
        }
        ProductSubAttributeValueDao productSubAttributeValueDao = new ProductSubAttributeValueDao();
        productSubAttributeValueDao.setId(valueId);
        productSubAttributeValueDao.setKeyId(keyId);
        productSubAttributeValueDao.setValue(newValue);
        productSubAttributeValueMapper.insert(productSubAttributeValueDao);

        Map<Integer, Integer> valueCounts = getValueCountsByProductId(productId, keyId);
        System.out.println("valueCounts: " + valueCounts + ". Total: " + valueCounts.size());
        List<Integer> instanceIds = productSubInstanceService.insertBatchByProductId(productId, valueCounts);

        List<List<Integer>> valueIds = getValueIdsByProductId(productId, keyId, valueId);
        System.out.println("valueIds: " + valueIds + ". Total: " + valueIds.size() + ", shape: " +
                valueIds.stream().map(list -> String.valueOf(list.size())).toList());
        productSubInstanceHasAttributeService.insertInstancesForNewValue(valueIds, instanceIds);
    }

    @Override
    public Map<Integer, Integer> getValueCountsByProductId(int productId, int excludedKeyId) {
        Map<Integer, Integer> map = new HashMap<>();
        productSubAttributeKeyMapper.getKeyIdsByProductId(productId)
                .forEach(keyId -> {
                    if (keyId != excludedKeyId) {
                        int valueCount = productSubAttributeValueMapper.getValueCountByKeyId(keyId);
                        map.put(keyId, valueCount);
                    }
                });
        return map;
    }

    @Override
    public List<List<Integer>> getValueIdsByProductId(int productId, int excludedKeyId, int newValueId) {
        List<List<Integer>> list = new ArrayList<>();
        productSubAttributeKeyMapper.getKeyIdsByProductId(productId)
                .forEach(keyId -> {
                    if (keyId == excludedKeyId) {
                        list.add(List.of(newValueId));
                    } else {
                        list.add(productSubAttributeValueMapper.getValueIdsByKeyId(keyId));
                    }
                });
        return list;
    }

    @Override
    public void updateProductSubInstanceName(int productId, String attribute, String oldName, String newName) {
        productSubAttributeValueMapper.updateByKeyName(productId, attribute, oldName, newName);
    }

    @Override
    public void removeProductSubAttributeValue(int productId, String attribute) {
        productSubAttributeKeyMapper.deleteByName(productId, attribute);
    }

    @Override
    public void removeProductSubInstances(int productId, String attribute, String optionName) {
        productSubAttributeValueMapper.deleteByKeyName(productId, attribute, optionName);
    }

    public List<Integer> getValueIdsBySelectedOptions(int productId, Map<String, String> options) {
        List<Integer> valueIds = new ArrayList<>();
        options.forEach((key, value) -> {
            int keyId = productSubAttributeKeyMapper.getId(productId, key);
            int valueId = productSubAttributeValueMapper.getId(value, keyId);
            valueIds.add(valueId);
        });
        return valueIds;
    }

    @Override
    public int findInstanceId(int productId, Map<String, String> options) {
        List<Integer> valueIds = getValueIdsBySelectedOptions(productId, options);
        return productSubInstanceHasAttributeMapper.findInstanceIdWithAllAttributes(valueIds, valueIds.size());
    }

    @Override
    public void updateDetails(int instanceId, Double newPrice, Integer newStock, Integer newModelIsOnSale) {
        if (newPrice != null) {
            productSubInstanceMapper.updatePrice(instanceId, newPrice);
        }
        if (newStock != null) {
            productSubInstanceMapper.updateStock(instanceId, newStock);
        }
        if (newModelIsOnSale != null) {
            productSubInstanceMapper.updateIsOnSale(instanceId, newModelIsOnSale);
        }
    }

    @Override
    public List<ProductDao> searchProductsByKeyword(String keyword) {
        return productMapper.searchProductsByKeyword(keyword);
    }
}
