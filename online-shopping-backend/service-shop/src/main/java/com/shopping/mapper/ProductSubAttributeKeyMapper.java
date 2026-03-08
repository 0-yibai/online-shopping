package com.shopping.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shopping.entity.dao.ProductSubAttributeKeyDao;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductSubAttributeKeyMapper extends BaseMapper<ProductSubAttributeKeyDao> {

    @Update("update product_sub_attribute_key set name = #{new_name} " +
            "where product_id = #{product_id} and name = #{old_name}")
    void updateName(@Param("product_id") int productId, @Param("old_name") String oldName, @Param("new_name") String newName);

    @Select("select id from product_sub_attribute_key where product_id = #{product_id} and name = #{name}")
    Integer getId(@Param("product_id") int productId, @Param("name") String name);

    @Select("select id from product_sub_attribute_key where product_id = #{product_id}")
    List<Integer> getKeyIdsByProductId(@Param("product_id") int productId);

    @Delete("delete from product_sub_attribute_key where product_id = #{product_id} and name = #{name}")
    void deleteByName(@Param("product_id") int productId, @Param("name") String name);
}
