package com.shopping.entity;

import lombok.Data;

/**
 * 表示单一产品下的一种型号特征，如白色，35码，无气垫。用于标记产品型号。
 */
@Data
public class ProductSubAttributeValue {
    String attribute;  // 特征的所属类型，如颜色，大小，是否带气垫
    String value;
}
