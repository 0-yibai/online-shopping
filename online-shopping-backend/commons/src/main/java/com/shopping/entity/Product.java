package com.shopping.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import org.apache.ibatis.type.BooleanTypeHandler;

import java.util.List;

@Data
public class Product {
    int id;
    String name;
    String displayName;
    List<ProductSuperTag> tags;
    List<String> subClasses;  // 型号特征的类名
    List<ProductSubInstance> models;  // 所有可销售的单一型号，为各组型号标签的笛卡尔积
    boolean isOnSale;
}
