package com.streamvibe.security;

import com.streamvibe.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UserPrincipal implements UserDetails {

    private final Long id;
    private final String actualUsername;
    private final String email;
    private final String passwordHash;

    public UserPrincipal(Long id, String actualUsername, String email, String passwordHash) {
        this.id = id;
        this.actualUsername = actualUsername;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public static UserPrincipal build(User user) {
        return new UserPrincipal(user.getId(), user.getUsername(), user.getEmail(), user.getPasswordHash());
    }

    public Long getId() {
        return id;
    }

    // the real account username (not to be confused with UserDetails#getUsername below)
    public String getActualUsername() {
        return actualUsername;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // single role setup for now, everyone is a normal user
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return passwordHash;
    }

    @Override
    public String getUsername() {
        // Spring Security authenticates using email as the principal "username" field
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
