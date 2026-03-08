package com.shopping;

import com.shopping.entity.dao.*;
import com.shopping.mapper.*;
import com.shopping.service.ShopService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ShopApplicationTest {

    @Autowired
    ShopMapper shopMapper;

    @Test
    public void contextLoads() {
        System.out.println(shopMapper.selectById(1000));
    }
}
