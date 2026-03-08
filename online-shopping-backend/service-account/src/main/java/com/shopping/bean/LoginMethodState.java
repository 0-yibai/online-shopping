package com.shopping.bean;

import com.shopping.entity.enums.LoginMethod;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class LoginMethodState {
    LoginMethod loginMethod;
}
