package com.shopping.aop;

import com.shopping.bean.CustomUserDetails;
import com.shopping.service.UsernameTypeService;
import jakarta.annotation.Resource;
import lombok.NonNull;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CustomUserDetailsAop {

    @Resource
    UsernameTypeService usernameTypeService;

    @AfterReturning("execution(void com.shopping.bean.CustomUserDetails.setUsername(String))")
    public void setUsernameType(@NonNull JoinPoint joinPoint) {
        CustomUserDetails userDetails = (CustomUserDetails) joinPoint.getThis();
        String username = joinPoint.getArgs()[0].toString();
        userDetails.setLoginUsernameType(usernameTypeService.getDistinguishedType(username));
    }
}