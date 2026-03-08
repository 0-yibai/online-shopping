package com.shopping.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderStatus {
    CART(0), PAID(1), SENT(2), DELIVERED(3), RECEIVED(4);

    @EnumValue
    private final int code;
}
