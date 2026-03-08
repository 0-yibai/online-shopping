package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shopping.entity.enums.OrderStatus;
import lombok.Data;

@Data
@TableName("order")
public class OrderDao {
    @TableId
    int id;
    int productSubInstanceId;
    OrderStatus orderStatus;
    int buyerId;
    int quantity;
}
