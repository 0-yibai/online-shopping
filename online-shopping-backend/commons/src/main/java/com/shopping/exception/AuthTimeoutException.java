package com.shopping.exception;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

/*
    Logically speaking, this class should not inherit from UsernameNotFoundException. It is
    implemented in this way because the UserDetailsService interface poses the restriction
    that only UsernameNotFoundException shall be thrown.
 */
public class AuthTimeoutException extends UsernameNotFoundException {
    public AuthTimeoutException(String message) {
        super(message);
    }
}
