package com.shopping.bean;

import com.shopping.entity.enums.UsernameType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
public class CustomUserDetails implements UserDetails {

    @Getter @Setter
    private UsernameType loginUsernameType;

    @Setter
    private String username;

    @Setter
    private String password;

    @Setter
    private Collection<? extends GrantedAuthority> authorities;

    @Setter
    private boolean isAccountNonLocked;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.isAccountNonLocked;
    }
}
