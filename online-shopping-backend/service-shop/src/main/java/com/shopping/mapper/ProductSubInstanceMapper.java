package com.shopping.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shopping.entity.dao.ProductSubInstanceDao;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ProductSubInstanceMapper extends BaseMapper<ProductSubInstanceDao> {

    @Update("update product_sub_instance set price = #{price} where id = #{id}")
    void updatePrice(@Param("id") int id, @Param("price") double price);

    @Update("update product_sub_instance set quantity_in_stock = #{stock} where id = #{id}")
    void updateStock(@Param("id") int id, @Param("stock") int stock);

    @Update("update product_sub_instance set is_on_sale = #{isOnSale} where id = #{id}")
    void updateIsOnSale(@Param("id") int id, @Param("isOnSale") int isOnSale);
}
