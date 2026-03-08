package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("product_sub_instance")
public class ProductSubInstanceDao {
    @TableId
    int id;
    int productId;
    double price;
    int quantityInStock;
    int isOnSale;
}
