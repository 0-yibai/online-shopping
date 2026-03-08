package com.shopping.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shopping.entity.Product;
import com.shopping.entity.ProductSubInstance;
import com.shopping.entity.dao.ProductDao;

import java.util.List;
import java.util.Map;

public interface ProductService extends IService<ProductDao> {
    Product getProductById(int id);
    List<ProductSubInstance> getModelsByProductId(int productId);
    /**
     * @return productId
     */
    int createProductInShop(String productName, int shopId);
    boolean isProductFromOwner(int productId, String username);

    void addNewProductSubAttributeValue(int productId, String newGroupName);
    void updateProductSubAttributeValue(int productId, String oldValue, String newValue);
    void appendProductSubInstances(int productId, String attribute, String newValue);

    List<List<Integer>> getValueIdsByProductId(int productId, int excludedKeyId, int newValueId);

    void updateProductSubInstanceName(int productId, String attribute, String oldName, String newName);
    void removeProductSubAttributeValue(int productId, String attribute);
    void removeProductSubInstances(int productId, String attribute, String optionName);

    Map<Integer, Integer> getValueCountsByProductId(int productId, int excludedKeyId);

    int findInstanceId(int productId, Map<String, String> options);

    void updateDetails(int instanceId, Double newPrice, Integer newStock, Integer newModelIsOnSale);

    List<ProductDao> searchProductsByKeyword(String keyword);
}
