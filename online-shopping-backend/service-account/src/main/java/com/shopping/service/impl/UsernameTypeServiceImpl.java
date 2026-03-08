package com.shopping.service.impl;

import com.shopping.entity.enums.UsernameType;
import com.shopping.service.UsernameTypeService;
import lombok.NonNull;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.stereotype.Service;

@Service
public class UsernameTypeServiceImpl implements UsernameTypeService {

    public UsernameType getDistinguishedType(@NonNull String username) {
        if (username.contains("@")) {
            return UsernameType.EMAIL;
        } else if (NumberUtils.isDigits(username)) {
            return UsernameType.PHONE;
        }
        return UsernameType.USERNAME;
    }
}
