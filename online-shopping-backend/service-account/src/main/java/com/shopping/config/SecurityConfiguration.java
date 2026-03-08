package com.shopping.config;

import com.google.gson.Gson;
import com.shopping.entity.vo.TextResponse;
import com.shopping.filter.JwtAuthenticationFilter;
import com.shopping.filter.LoginMethodFilter;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Resource
    UserDetailsService userDetailsService;

    @Resource
    LoginMethodFilter loginMethodFilter;

    @Resource
    JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/login/otp", "/register/**", "/v3/api-docs", "/swagger-ui.html",
                            "/reset/password").permitAll();
                    auth.anyRequest().authenticated();
                })
                .formLogin(conf -> {
                    /*
                      表单登录要求3个参数：username, password, type
                      关于type的值，请参照LoginMethodFilter类
                     */
                    conf.loginPage("/login");
                    conf.defaultSuccessUrl("/");
                    conf.loginProcessingUrl("/doLogin");
                    conf.successHandler((req, res, auth) ->
                            req.getRequestDispatcher("/").forward(req, res)
                    );
                    conf.failureHandler((req, res, auth) ->
                            req.getRequestDispatcher("/login").forward(req, res)
                    );
                    conf.permitAll();
                })
                .sessionManagement(conf -> {
                    conf.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
                })
                .userDetailsService(userDetailsService)
                .addFilterBefore(loginMethodFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    private CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:63342"));
        configuration.setAllowedMethods(List.of("GET", "POST", "OPTIONS", "DELETE", "PUT"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/doLogin", configuration);
        source.registerCorsConfiguration("/login", configuration);
        source.registerCorsConfiguration("/logout", configuration);
        source.registerCorsConfiguration("/", configuration);
        source.registerCorsConfiguration("/login/**", configuration);
        source.registerCorsConfiguration("/reset/password", configuration);
        source.registerCorsConfiguration("/home", configuration);
        source.registerCorsConfiguration("/register/**", configuration);

        return source;
    }
}
