package com.shopping.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shopping.entity.Shop;
import com.shopping.entity.dao.ShopDao;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ShopMapper extends BaseMapper<ShopDao> {

    @Select("select * from shop where owner_id = (" +
            "select id from account where username = #{username})")
    List<ShopDao> getShopsByUsername(String username);

    @Select("select * from shop where id = #{shopId} and owner_id = (" +
            "select id from account where username = #{username})")
    ShopDao getShopByShopIdAndUsername(int shopId, String username);
}
