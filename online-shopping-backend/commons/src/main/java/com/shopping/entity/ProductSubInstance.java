package com.shopping.entity;

import lombok.Data;

import java.util.List;

/**
 * 表示作为最小销售单元的单一产品型号。
 */
@Data
public class ProductSubInstance {
    int id;
    List<ProductSubAttributeValue> tags;  // 型号标签的值，如：[白色, 35码，无气垫]
    double price;  // 单价
    int quantityInStock;
    boolean isOnSale;
}
