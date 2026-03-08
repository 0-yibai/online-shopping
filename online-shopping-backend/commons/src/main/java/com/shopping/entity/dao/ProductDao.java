package com.shopping.entity.dao;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.ibatis.type.BooleanTypeHandler;

@Data
@TableName("product")
public class ProductDao {
    @TableId
    int id;
    String name;
    String displayName;
    int isOnSale;
}
