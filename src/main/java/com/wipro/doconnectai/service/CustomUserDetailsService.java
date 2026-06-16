package com.wipro.doconnectai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//import com.wipro.doconnectai.entity.*;
import com.wipro.doconnectai.repository.UserRepository;
 
@Service
public class CustomUserDetailsService
        implements UserDetailsService {
 
    @Autowired
    private UserRepository repository;
 
    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {
 
        com.wipro.doconnectai.entity.User user =
                repository.findByUsername(username).orElse(null);
 
        if (user == null) {
 
            throw new UsernameNotFoundException(
                    "User Not Found");
        }
 
        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .build();
    }
}