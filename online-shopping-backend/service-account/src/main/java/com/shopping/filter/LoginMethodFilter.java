package com.shopping.filter;

import com.shopping.bean.LoginMethodState;
import com.shopping.entity.enums.LoginMethod;
import jakarta.annotation.Resource;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class LoginMethodFilter extends OncePerRequestFilter {

    @Resource
    LoginMethodState loginMethodState;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        String type = request.getParameter("type");
        if (type == null) {
            loginMethodState.setLoginMethod(LoginMethod.EMPTY);
        } else if (type.equals("password")) {
            loginMethodState.setLoginMethod(LoginMethod.PASSWORD);
        } else if (type.equals("passkey")) {
            loginMethodState.setLoginMethod(LoginMethod.PASSKEY);
        }
        filterChain.doFilter(request, response);
    }
}
