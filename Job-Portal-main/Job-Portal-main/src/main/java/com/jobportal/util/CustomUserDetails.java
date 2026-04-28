package com.jobportal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.jobportal.entity.Users;
import com.jobportal.entity.UsersType;

public class CustomUserDetails implements UserDetails {

    private Users user;

    public CustomUserDetails(Users user) {
        this.user = user;
    }

    @Override
public Collection<? extends GrantedAuthority> getAuthorities() {
    UsersType usersType = user.getUserTypeId();
    List<SimpleGrantedAuthority> authorities = new ArrayList<>();
    
    if (usersType != null && usersType.getUserTypeName() != null) {
        authorities.add(new SimpleGrantedAuthority(usersType.getUserTypeName()));
    }
    
    return authorities;
}

@Override
public boolean isEnabled() {
    return user.isActive(); // ✅ đọc từ DB thay vì hardcode true
}

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getEmail();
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

    
}
