package com.shopping.constants;

import java.util.Arrays;
import java.util.List;

public class JwtConstants {
    public static final String ISSUER = "http://localhost:8081";
    public static final List<String> AUDIENCE = Arrays.asList(
            "http://localhost:8081",
            "http://localhost:8082",
            "http://localhost:8083"
    );
}
