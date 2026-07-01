package com.example.electric_billing.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.electric_billing.entity.Role;
import com.example.electric_billing.entity.User;
import com.example.electric_billing.repository.RoleRepository;
import com.example.electric_billing.repository.UserRepository;
import com.example.electric_billing.request.RegisterRequest;

import io.jsonwebtoken.security.Password;

@Service
public class AuthService {
    
    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    private RoleRepository roleRepository;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    public void register(RegisterRequest request) {
        // TODO Auto-generated method stub
        if(userRepository.existsByUsername(request.getUsername())){
            throw new RuntimeException("Username already exists");
        }

        Set<Role> roles = new HashSet<>();
        roleRepository.findByName("CUSTOMER").ifPresent(roles::add);
        User user = User.builder()
        .username(request.getUsername())
        .password(passwordEncoder.encode(request.getPassword()))
        .roles(roles)
        .build();
        userRepository.save(user);
    }
}
