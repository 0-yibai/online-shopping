package com.shopping.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.shopping.entity.dao.ProductDao;
import com.shopping.entity.vo.ProductModelUpdateVo;
import com.shopping.entity.vo.Response;
import com.shopping.exception.BusinessException;
import com.shopping.service.ProductService;
import com.shopping.service.ShopService;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    @Resource
    ProductService productService;
    @Autowired
    private ShopService shopService;

    @GetMapping("/product/{id}")
    public JsonNode findProductById(@PathVariable int id) {
        return Response.success(productService.getProductById(id)).toJson();
    }

    @PostMapping("/product/add")
    public JsonNode addProduct(@RequestParam int shopId,
                               @RequestParam String productName) throws BusinessException {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = userDetails.getUsername();
        if (!shopService.isShopFromOwner(shopId, username)) {
            throw new AuthorizationDeniedException("shop not from this user");
        }
        int productId = productService.createProductInShop(productName, shopId);
        return Response.success(productService.getProductById(productId)).toJson();
    }

    @PostMapping("/product/update/basics")
    public JsonNode updateProductBasics(@RequestParam int productId,
                                        @RequestParam String productName,
                                        @RequestParam String displayName,
                                        @RequestParam int isOnSale) throws BusinessException {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = userDetails.getUsername();
        if (!productService.isProductFromOwner(productId, username)) {
            throw new AuthorizationDeniedException("product not from this user");
        }
        ProductDao productDao = new ProductDao();
        productDao.setId(productId);
        productDao.setName(productName);
        productDao.setDisplayName(displayName);
        productDao.setIsOnSale(isOnSale);
        productService.updateById(productDao);
        return Response.success(productService.getProductById(productId)).toJson();
    }

    @Transactional
    @PostMapping("/product/update/model")
    public JsonNode updateProductModel(@RequestBody ProductModelUpdateVo productModelUpdateVo) {
        int productId = productModelUpdateVo.getProductId();

        String newGroup = productModelUpdateVo.getNewGroup();
        if (!newGroup.isEmpty()) {
            productService.addNewProductSubAttributeValue(productId, newGroup);
        }

        List<Object> modelOptionAppendList = productModelUpdateVo.getModelOptionAppendList();
        if (!modelOptionAppendList.isEmpty()) {
            modelOptionAppendList.forEach(modelOptionAppend -> {
                @SuppressWarnings(value = "unchecked")
                Map<String, Object> map = (Map<String, Object>) modelOptionAppend;
                productService.appendProductSubInstances(productId,
                        (String) map.get("initialGroupName"), (String) map.get("newGroupOption"));
            });
        }

        List<Object> modelOptionUpdateList = productModelUpdateVo.getModelOptionUpdateList();
        if (!modelOptionUpdateList.isEmpty()) {
            modelOptionUpdateList.forEach(group -> {
                @SuppressWarnings(value = "unchecked")
                Map<String, Object> map = (Map<String, Object>) group;
                String initialGroupName = (String) map.get("initialGroupName");
                @SuppressWarnings(value = "unchecked")
                List<Object> newGroupOption = (List<Object>) map.get("newGroupOption");
                if (!newGroupOption.isEmpty()) {
                    newGroupOption.forEach(modelOptionUpdate -> {
                        @SuppressWarnings(value = "unchecked")
                        Map<String, String> map2 = (Map<String, String>) modelOptionUpdate;
                        productService.updateProductSubInstanceName(productId, initialGroupName,
                                map2.get("initialOptionName"), map2.get("newOptionName")
                        );
                    });
                }
            });
        }

        List<Object> removedGroups = productModelUpdateVo.getRemovedGroups();
        if (!removedGroups.isEmpty()) {
            removedGroups.forEach(removedGroup -> {
                productService.removeProductSubAttributeValue(productId, removedGroup.toString());
            });
        }

        List<Object> removedOptions = productModelUpdateVo.getRemovedOptions();
        if (!removedOptions.isEmpty()) {
            removedOptions.forEach(group -> {
                @SuppressWarnings(value = "unchecked")
                Map<String, Object> map = (Map<String, Object>) group;
                String initialGroupName = (String) map.get("group");
                @SuppressWarnings(value = "unchecked")
                List<Object> optionsToRemove = (List<Object>) map.get("options");
                if (!optionsToRemove.isEmpty()) {
                    optionsToRemove.forEach(option -> {
                        productService.removeProductSubInstances(productId, initialGroupName, option.toString());
                    });
                }
            });
        }

        List<Object> selectedOptionsList = productModelUpdateVo.getSelectedOptionsList();
        if (!selectedOptionsList.isEmpty()) {
            Map<String, Object> optionDetails = productModelUpdateVo.getOptionDetails();
            Map<String, String> options = new HashMap<>();
            selectedOptionsList.forEach(option -> {
                @SuppressWarnings("unchecked")
                Map<String, String> map = (Map<String, String>) option;
                options.put(map.get("group"), map.get("option"));
            });
            Double newPrice = null;
            Integer newStock = null;
            Integer newModelIsOnSale = null;
            if (!optionDetails.get("newPrice").toString().isEmpty()) {
                newPrice = Double.parseDouble(optionDetails.get("newPrice").toString());
            }
            if (StringUtils.isNumeric(optionDetails.get("newStock").toString())) {
                newStock = Integer.parseInt(optionDetails.get("newStock").toString());
            }
            if (StringUtils.isNumeric(optionDetails.get("newModelIsOnSale").toString())) {
                newModelIsOnSale = Integer.parseInt(optionDetails.get("newModelIsOnSale").toString());
            }
            int instanceId = productService.findInstanceId(productId, options);
            productService.updateDetails(instanceId, newPrice, newStock, newModelIsOnSale);
        }

        // Updating group name has to be done the last, because previous procedures
        // rely upon initial group name.
        List<Object> modelGroupNameUpdateList = productModelUpdateVo.getModelGroupNameUpdateList();
        if (!modelGroupNameUpdateList.isEmpty()) {
            modelGroupNameUpdateList.forEach(modelGroupNameUpdate -> {
                @SuppressWarnings(value = "unchecked")
                Map<String, Object> map = (Map<String, Object>) modelGroupNameUpdate;
                productService.updateProductSubAttributeValue(productId,
                        (String) map.get("initialGroupName"), (String) map.get("newGroupName"));
            });
        }
        return Response.success(null).toJson();
    }
}
