package com.example.electric_billing.service;

import com.example.electric_billing.repository.ElectricityTierRepository;
import com.example.electric_billing.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.electric_billing.entity.ElectricHistory;
import com.example.electric_billing.entity.ElectricityTier;
import com.example.electric_billing.entity.User;
import com.example.electric_billing.exception.DuplicateResourceException;
import com.example.electric_billing.repository.ElectricHistoryRepository;
import com.example.electric_billing.request.ElectricHistoryRequest;
import com.example.electric_billing.response.UserResponse;

@Service
public class ElectricHistoryService {
    private final ElectricHistoryRepository electricHistoryRepository;

    private final UserRepository userRepository;

    private final UserService userService;

    private final ElectricityTierRepository electricityTierRepo;

    private final EmailService emailService;

    public ElectricHistoryService(ElectricHistoryRepository electricHistoryRepository, UserService userService, ElectricityTierRepository electricityTierRepo, UserRepository userRepository, EmailService emailService) {
        this.electricHistoryRepository = electricHistoryRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.electricityTierRepo = electricityTierRepo;
        this.emailService = emailService;
    }

    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    public List<ElectricHistory> getAllElectricHistoryByUser(long userId) {
        // TODO Auto-generated method stub
        return electricHistoryRepository.findByUserId(userId);
        // throw new UnsupportedOperationException("Unimplemented method 'getAllElectricHistoryByUser'");
    }

    public ElectricHistory addElectricHistoryByUser(long userId, ElectricHistoryRequest historyRequest) {
        // TODO Auto-generated method stub
        User user = userService.getUserById(userId);
        List<ElectricityTier> tiers = electricityTierRepo.findAll();


        // if(electricHistoryRepository.existsByUserIdAndMonth(userId, historyRequest.getMonth())) {
        //     throw new DuplicateResourceException("Electric history for this month already exists for the user.");
        // }

        long totalPrice = calculatePrice(historyRequest.getKwh(), tiers);

        ElectricHistory electricHistory = ElectricHistory.builder()
                                                        .user(user)
                                                        .kwH(historyRequest.getKwh())
                                                        .totalPrice(totalPrice)
                                                        .build();

        ElectricHistory savedHistory = electricHistoryRepository.save(electricHistory);

        emailService.sendEmailAsync(user.getUsername(), historyRequest.getKwh(), totalPrice);

        return savedHistory;
        // throw new UnsupportedOperationException("Unimplemented method 'addElectricHistory'");
    }

    private long calculatePrice(int kwh, List<ElectricityTier> tiers) {
        // TODO Auto-generated method stub
        long totalPrice = 0;
        for(ElectricityTier tier : tiers){
            if(kwh < tier.getFromKwH()) break;
            if(tier.getFromKwH() != 0) {
                int usedKwh = Math.min(kwh, tier.getToKwH()) - tier.getFromKwH() + 1;
                totalPrice += usedKwh * tier.getPricePerKwH();
            }else{
                int usedKwh = Math.min(kwh, tier.getToKwH()) - tier.getFromKwH();
                totalPrice += usedKwh * tier.getPricePerKwH();
            }
        }
        return totalPrice;

        //
    }

    public List<ElectricHistory> getAllElectricHistory() {
        // TODO Auto-generated method stub
        return electricHistoryRepository.findAll();
        // throw new UnsupportedOperationException("Unimplemented method 'getAllElectricHistory'");
    }

    public ElectricHistory getElectricHistoryById(long id) {
        // TODO Auto-generated method stub
        return electricHistoryRepository.findById(id).orElse(null);
        // throw new UnsupportedOperationException("Unimplemented method 'getElectricHistoryById'");
    }

    public List<ElectricHistory> getMyElectricHistory(String username) {
        // TODO Auto-generated method stub
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

        return electricHistoryRepository.findByUserId(user.getId());
    }

}
