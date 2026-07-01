package com.example.electric_billing.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.electric_billing.request.LoginRequest;
import com.example.electric_billing.request.RegisterRequest;
import com.example.electric_billing.security.JwtUtil;
import com.example.electric_billing.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;

    private AuthenticationManager authenticationManager;

    private JwtUtil jwtUtil;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request){
        // TODO Auto-generated method stub
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = (UserDetails) auth.getPrincipal();

        return jwtUtil.generateToken(userDetails.getUsername(),
            userDetails.getAuthorities().iterator().next().getAuthority());
    }


    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request){
        // TODO Auto-generated method stub
        authService.register(request);
        return "User registered successfully";
    }
}
