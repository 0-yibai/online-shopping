package com.shopping.service;

import com.shopping.entity.enums.UsernameType;
import lombok.NonNull;

public interface UsernameTypeService {
    UsernameType getDistinguishedType(@NonNull String username);
}
