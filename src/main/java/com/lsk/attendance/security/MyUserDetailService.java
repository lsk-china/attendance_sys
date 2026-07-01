package com.lsk.attendance.security;

import com.lsk.attendance.mapper.UserMapper;
import com.lsk.attendance.model.User;
import com.lsk.attendance.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class MyUserDetailService implements UserDetailsService {
    @Resource
    private UserService userService;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Bean
    public PasswordEncoder passwordEncoderBean() {
        return passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (username.isEmpty()) {
            throw new UsernameNotFoundException("Username is empty");
        }
        User user = userService.queryUserByName(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        String password = passwordEncoder.encode(user.getPassword());
        return
           new org.springframework.security.core.userdetails.User(username, password, new ArrayList<>());
    }
}
