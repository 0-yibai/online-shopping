package com.shopping.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shopping.entity.dao.ProductDao;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper extends BaseMapper<ProductDao> {

    @Select("select * from product where id = #{productId} and id in (" +
            "select product_id from sell where shop_id in (" +
            "select shop_id from shop where owner_id = (" +
            "select id from account where username = #{username})))")
    ProductDao selectProductByIdAndUsername(int productId, String username);

    @Select("select * from product where name like '%#{keyword}%' or display_name like '%#{keyword}%'")
    List<ProductDao> searchProductsByKeyword(String keyword);
}
