package com.shopping.entity.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ProductModelUpdateVo {
    int productId;
    String newGroup;
    List<Object> modelGroupNameUpdateList;
    List<Object> modelOptionAppendList;
    List<Object> modelOptionUpdateList;
    List<Object> removedGroups;
    List<Object> removedOptions;
    List<Object> selectedOptionsList;
    Map<String, Object> optionDetails;
}
