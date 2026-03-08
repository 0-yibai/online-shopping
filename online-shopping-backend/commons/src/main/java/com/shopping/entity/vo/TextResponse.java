package com.shopping.entity.vo;

public class TextResponse {
    String status;
    String message;

    private TextResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public static TextResponse success(String message) {
        return new TextResponse("success", message);
    }

    public static TextResponse fail(String message) {
        return new TextResponse("fail", message);
    }
}
