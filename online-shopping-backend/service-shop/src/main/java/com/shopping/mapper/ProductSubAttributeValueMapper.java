package com.shopping.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shopping.entity.ProductSubAttributeValue;
import com.shopping.entity.dao.ProductSubAttributeValueDao;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductSubAttributeValueMapper extends BaseMapper<ProductSubAttributeValueDao> {
    
    @Select("select name attribute, value from product_sub_attribute_value left join product_sub_attribute_key " +
            "on key_id = product_sub_attribute_key.id where product_sub_attribute_value.id = #{id};")
    ProductSubAttributeValue selectAttributeById(int id);

    @Insert("insert into product_sub_attribute_value(value, key_id) values (" +
            "#{value}, (select id from product_sub_attribute_key where name = #{key} and product_id = #{product_id}))")
    void insertByKeyName(@Param("product_id") int productId, @Param("attribute") String key, @Param("value") String value);

    @Update("update product_sub_attribute_value set value = #{new_value} " +
            "where value = #{old_value} and key_id = (select id from product_sub_attribute_key where name = #{key} and product_id = #{product_id})")
    void updateByKeyName(@Param("product_id") int productId, @Param("key") String key, @Param("old_value") String oldValue, @Param("new_value") String newValue);

    @Select("select count(*) from product_sub_attribute_value where key_id = #{key_id}")
    int getValueCountByKeyId(@Param("key_id") int keyId);

    @Select("select id from product_sub_attribute_value where key_id = #{key_id}")
    List<Integer> getValueIdsByKeyId(@Param("key_id") int keyId);

    @Delete("delete from product_sub_attribute_value where value = #{value} and key_id = (" +
            "select id from product_sub_attribute_key where name = #{key} and product_id = #{product_id})")
    void deleteByKeyName(@Param("product_id") int productId, @Param("key") String attribute, @Param("value") String optionName);

    @Select("select id from product_sub_attribute_value where value = #{value} and key_id = #{key_id}")
    int getId(@Param("value") String value, @Param("key_id") int keyId);
}
