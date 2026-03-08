package com.shopping.controller;

import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.gson.Gson;
import com.shopping.entity.Shop;
import com.shopping.entity.bo.AccountBo;
import com.shopping.entity.vo.Response;
import com.shopping.entity.vo.TextResponse;
import com.shopping.exception.BusinessException;
import com.shopping.service.*;
import com.shopping.utils.JwtUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;
import java.util.HashMap;
import java.util.Map;

@RestController
public class AccountController {

    @Resource
    AccountService accountService;

    @Resource
    OtpService otpService;

    @Resource
    RegisterService registerService;

    @Resource
    PasswordResetService passwordResetService;

    @Resource
    Gson gson;

    @Resource
    JwtUtils jwtUtils;

    @RequestMapping("/login")
    public ObjectNode login() {
        return Response.fail(401, "auth failed. please login again").toJson();
    }

    @PostMapping("/")
    public ObjectNode index() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String usernameField = userDetails.getUsername();
        String username = accountService.getBoByAutoType(usernameField).getUsername();
        Jwt jwt = jwtUtils.createJwt(username);
        String token = jwt.getTokenValue();

        AccountBo accountBo = accountService.getBoByAutoType(username);

        Map<String, Object> data = new HashMap<>();
        data.put("account", accountBo);
        data.put("token", token);
        return Response.success(data).toJson();
    }

    @PostMapping("/login/otp")
    public String loginOTP(@RequestParam("email") String email) {
        if (!accountService.isEmailExist(email)) {
            throw new UsernameNotFoundException(email);
        }
        otpService.sendOtpTo(email);
        return gson.toJson(TextResponse.success("OTP sent"));
    }

    @PostMapping("/register/otp")
    public String registerOTP(@RequestParam("email") String email) {
        if (accountService.isEmailExist(email)) {
            throw new BusinessException("email exist");
        }
        otpService.sendOtpTo(email);
        return gson.toJson(TextResponse.success("OTP sent"));
    }

    @PostMapping("/register/user")
    public String registerAsUser(@RequestParam("email") String email,
                                 @RequestParam("password") String password) throws AuthenticationException {
        AccountBo accountBo = registerService.registerAsUser(email, password);
        return gson.toJson(accountBo);
    }

    @PostMapping("/register/enterprise")
    public String registerAsEnterprise(@RequestParam("username") String username,
                                       @RequestParam("email") String email,
                                       @RequestParam("phone") String phone,
                                       @RequestParam("password") String password) throws AuthenticationException {
        AccountBo accountBo = registerService.registerAsEnterprise(username, email, phone, password);
        return gson.toJson(accountBo);
    }

    @PostMapping("/check/username")
    public String checkUsername(@RequestParam("username") String username) {
        return accountService.isUsernameExist(username)
                ? gson.toJson(TextResponse.success("present"))
                : gson.toJson(TextResponse.fail("absent"));
    }

    @PostMapping("/reset/password/verify")
    public String resetPasswordVerify(@RequestParam("email") String email,
                                      @RequestParam("passkey") String passkey,
                                      HttpSession httpSession) throws AuthenticationException {
        passwordResetService.getResetPermission(email, passkey, httpSession.getId());
        return gson.toJson(TextResponse.success("email verified"));
    }

    @PostMapping("/reset/password")
    public String resetPassword(@RequestParam("email") String email,
                                @RequestParam("password") String password,
                                HttpSession httpSession) throws AuthenticationException {
        AccountBo accountBo = passwordResetService.resetPassword(email, password, httpSession.getId());
        return gson.toJson(accountBo);
    }

    @PostMapping("open/shop")
    public String openShop(@RequestParam("accountId") int accountId,
                           @RequestParam("shopName") String shopName) {
        Shop shop = accountService.openShop(accountId, shopName);
        return gson.toJson(shop);
    }

    @GetMapping("/home")
    public ObjectNode homePage() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = userDetails.getUsername();
        return Response.success("home of " + username).toJson();
    }
}
