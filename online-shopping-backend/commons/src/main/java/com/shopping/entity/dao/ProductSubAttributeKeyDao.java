package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("product_sub_attribute_key")
public class ProductSubAttributeKeyDao {
    @TableId
    int id;
    String name;
    int productId;
}
