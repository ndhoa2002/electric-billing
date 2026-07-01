package com.example.electric_billing.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.electric_billing.entity.User;
import com.example.electric_billing.repository.UserRepository;
import com.example.electric_billing.response.UserResponse;

import jakarta.transaction.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<UserResponse> getAllUsers() {
        // TODO Auto-generated method stub
        return userRepository.findAll().stream()
            .map(user -> new UserResponse(user.getId(), user.getUsername())).toList();
        // throw new UnsupportedOperationException("Unimplemented method 'getAllUsers'");
    }

}
