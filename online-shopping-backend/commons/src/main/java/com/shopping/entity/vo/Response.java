package com.shopping.entity.vo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.http.HttpStatus;

public class Response<T> {
    int code;
    String status;
    T data;
    String message;

    private Response(int code, String status, T data, String message) {
        this.code = code;
        this.status = status;
        this.data = data;
        this.message = message;
    }

    public static <T> Response<T> success(T data) {
        return new Response<>(200, "success", data, null);
    }

    public static Response<?> fail(int code, String message) {
        HttpStatus status = HttpStatus.resolve(code);
        return new Response<>(code,
                status == null ? "unknown" : status.getReasonPhrase(),
                null, message);
    }

    public ObjectNode toJson() {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode result = mapper.createObjectNode();
        result.put("code", code);
        result.put("status", status);
        if (data != null) {
            result.set("data", mapper.valueToTree(data));
        }
        if (message != null) {
            result.put("message", message);
        }
        return result;
    }
}
