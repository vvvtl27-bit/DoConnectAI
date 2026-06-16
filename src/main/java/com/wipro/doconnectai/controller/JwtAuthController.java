package com.wipro.doconnectai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.DTO.*;
import com.wipro.doconnectai.service.JwtUtil;
 
@RestController
public class JwtAuthController {
 
    @Autowired
    private AuthenticationManager authenticationManager;
 
    @Autowired
    private JwtUtil jwtUtil;
 
    @PostMapping("/authenticate")
    public String authenticateAndGetToken(
            @RequestBody AuthRequest authRequest) {
 
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()));
 
        return jwtUtil.generateToken(authRequest.getUsername());
    }
}