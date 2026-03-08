package com.shopping.exception;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.gson.Gson;
import com.shopping.entity.vo.Response;
import com.shopping.entity.vo.TextResponse;
import io.swagger.v3.core.util.Json;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.AuthenticationException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @Resource
    Gson gson;

    public void logError(Exception e, HttpServletRequest request) {
        log.error("(Triggered by request to {}) {}", request.getRequestURI(), e.toString());
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public JsonNode handleUsernameNotFoundException(UsernameNotFoundException e, HttpServletRequest request) {
        logError(e, request);
        return Response.fail(404, "user not found").toJson();
    }

    @ExceptionHandler(AuthTimeoutException.class)
    public JsonNode handleAuthTimeoutException(AuthTimeoutException e, HttpServletRequest request) {
        logError(e, request);
        return Response.fail(401, "auth timeout").toJson();
    }

    @ExceptionHandler(AuthenticationException.class)
    public JsonNode handleAuthenticationException(AuthenticationException e, HttpServletRequest request) {
        logError(e, request);
        return Response.fail(401, "auth failed").toJson();
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public JsonNode handleAuthorizationDeniedException(AuthorizationDeniedException e, HttpServletRequest request) {
        logError(e, request);
        return Response.fail(403, "no permission").toJson();
    }

    @ExceptionHandler(BusinessException.class)
    public JsonNode handleBusinessException(BusinessException e, HttpServletRequest request) {
        logError(e, request);
        return Response.fail(400, e.getMessage()).toJson();
    }
}
