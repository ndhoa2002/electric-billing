package com.example.electric_billing.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.electric_billing.entity.ElectricityTier;
import com.example.electric_billing.request.ElectricTierRequest;
import com.example.electric_billing.service.ElectricTierService;

@RestController
@RequestMapping("/api/electricity-tiers")
public class ElectricityTierController {

    private final ElectricTierService electricTierService;

    public ElectricityTierController(ElectricTierService electricTierService) {
        this.electricTierService = electricTierService;
    }

    @GetMapping
    public List<ElectricityTier> getAllElectricityTiers(){
        return electricTierService.getAllElectricityTiers();
    }

    @GetMapping("/{id}")
    public ElectricityTier getElectricityTierById(@PathVariable long id) {
        // Logic to retrieve the electricity tier by ID from the database
        return electricTierService.getElectricityTierById(id); // Placeholder for actual implementation
    }  

    @PostMapping
    public ElectricityTier createElectricityTier(@RequestBody ElectricTierRequest request) {
        // Logic to save the electricity tier to the database
        return electricTierService.createElectricityTier(request);
    }

    @PutMapping("{id}")
    public ElectricityTier updateElectricityTier(@RequestBody ElectricityTier electricityTier, @PathVariable long id) {
        // Logic to update the electricity tier in the database
        return electricTierService.updateElectricityTier(electricityTier, id);
    }
}
