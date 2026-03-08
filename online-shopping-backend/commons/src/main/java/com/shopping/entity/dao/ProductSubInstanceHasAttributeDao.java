package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("product_sub_instance_has_attribute")
public class ProductSubInstanceHasAttributeDao {
    @TableId
    int id;
    int attributeValueId;
    int instanceId;
}
