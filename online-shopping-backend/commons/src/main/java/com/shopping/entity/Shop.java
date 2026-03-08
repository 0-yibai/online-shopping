package com.shopping.entity;

import com.shopping.entity.bo.AccountBo;
import lombok.Data;

import java.util.List;

@Data
public class Shop {
    int id;
    String name;
    AccountBo owner;
    List<Product> products;
}
