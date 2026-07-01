package com.example.electric_billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electric_billing.entity.ElectricHistory;

@Repository
public interface ElectricHistoryRepository extends JpaRepository<ElectricHistory, Long> {

    List<ElectricHistory> findByUserId(long userId);

    // boolean existsByUserIdAndMonth(long userId, String month);

    
}
