package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("shop")
public class ShopDao {
    @TableId
    int id;
    String name;
    int ownerId;
}
