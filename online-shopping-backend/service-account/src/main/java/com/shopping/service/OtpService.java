package com.shopping.service;

public interface OtpService {
    String generateOtp();
    void saveOtp(String email, String otp);
    void sendOtpTo(String email);
    boolean checkOtp(String email, String otp);
}
