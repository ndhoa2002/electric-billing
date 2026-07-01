package com.example.electric_billing.controller;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.electric_billing.entity.ElectricHistory;
import com.example.electric_billing.entity.User;
import com.example.electric_billing.request.ElectricHistoryRequest;
import com.example.electric_billing.response.UserResponse;
import com.example.electric_billing.service.ElectricHistoryService;

@RestController
// @RequestMapping("/api/electricity-history")
public class ElectricHistoryController {

    private final ElectricHistoryService electricHistoryService;

    public ElectricHistoryController(ElectricHistoryService electricHistoryService) {
        this.electricHistoryService = electricHistoryService;
    }

    @GetMapping("/users")
    public List<UserResponse> getAllUsers() {
        // Logic to retrieve all users from the database
        return electricHistoryService.getAllUsers(); // Placeholder for actual implementation
    }

    @GetMapping("/users/{id}/history")
    public List<ElectricHistory> getAllElectricHistoryByUser(@PathVariable long id) {
        // Logic to retrieve all electric history from the database
        return electricHistoryService.getAllElectricHistoryByUser(id); // Placeholder for actual implementation
    }

    @PostMapping("/users/{id}/history")
    public ElectricHistory addElectricHistoryByUser(@PathVariable long id, @RequestBody ElectricHistoryRequest historyRequest) {
        // Logic to add electric history to the database
        return electricHistoryService.addElectricHistoryByUser(id, historyRequest); // Placeholder for actual implementation
    }

    @GetMapping("/history")
    public List<ElectricHistory> getMyElectricHistory(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return electricHistoryService.getMyElectricHistory(username);
    }

}
