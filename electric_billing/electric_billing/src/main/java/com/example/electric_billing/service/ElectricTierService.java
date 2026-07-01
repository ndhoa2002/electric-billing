package com.example.electric_billing.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.electric_billing.entity.ElectricityTier;
import com.example.electric_billing.repository.ElectricityTierRepository;
import com.example.electric_billing.request.ElectricTierRequest;

@Service
public class ElectricTierService {
    
    private final ElectricityTierRepository electricityTierRepository;

    public ElectricTierService(ElectricityTierRepository electricityTierRepository) {
        this.electricityTierRepository = electricityTierRepository;
    }

    public List<ElectricityTier> getAllElectricityTiers() {
        return electricityTierRepository.findAll();
    }

    public ElectricityTier createElectricityTier(ElectricTierRequest request) {
        // Convert the request to an entity
        ElectricityTier tier = ElectricityTier.builder()
                .fromKwH(request.getFromKwH())
                .toKwH(request.getToKwH())
                .pricePerKwH(request.getPricePerKwH())
                .build();
        return electricityTierRepository.save(tier);
    }

    public ElectricityTier getElectricityTierById(long id) {
        return electricityTierRepository.findById(id).orElse(null);
    }

    public ElectricityTier updateElectricityTier(ElectricityTier electricityTier, long id) {
        ElectricityTier existingTier = getElectricityTierById(id);
        if (existingTier != null) {
            existingTier.setFromKwH(electricityTier.getFromKwH());
            existingTier.setToKwH(electricityTier.getToKwH());
            existingTier.setPricePerKwH(electricityTier.getPricePerKwH());
            return electricityTierRepository.save(existingTier);
        }
        return null;
    }
}
