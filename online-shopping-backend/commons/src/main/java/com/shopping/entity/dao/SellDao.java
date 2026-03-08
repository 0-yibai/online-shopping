package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sell")
public class SellDao {
    @TableId
    int id;
    int shopId;
    int productId;
}
