package com.shopping.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("Account")
public class Account {
    @TableId
    int id;
    String username;
    String email;
    String phone;
    String password;
}
