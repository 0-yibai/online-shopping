package com.shopping.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shopping.entity.dao.ProductSubInstanceHasAttributeDao;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductSubInstanceHasAttributeMapper extends BaseMapper<ProductSubInstanceHasAttributeDao> {

    @Select("select attribute_value_id from product_sub_instance_has_attribute where instance_id = #{instanceId}")
    List<Integer> selectAttributeIdsByInstanceId(int instanceId);

    @Insert("insert into product_sub_instance_has_attribute(attribute_value_id, instance_id) VALUES (" +
            "#{attribute_value_id}, #{instance_id})")
    void insertAutoId(@Param("attribute_value_id") int attributeValueId, @Param("instance_id") int instanceId);

    Integer findInstanceIdWithAllAttributes(List<Integer> attributeValueIds, Integer size);
}
