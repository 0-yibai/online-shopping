package com.shopping;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AccountApplication {

    public static ApplicationContext context;

    public static void main(String[] args) {
        context = SpringApplication.run(AccountApplication.class, args);
    }
}
