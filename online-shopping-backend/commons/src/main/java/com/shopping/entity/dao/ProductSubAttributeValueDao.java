package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("product_sub_attribute_value")
public class ProductSubAttributeValueDao {
    @TableId
    int id;
    String value;
    int keyId;
}
