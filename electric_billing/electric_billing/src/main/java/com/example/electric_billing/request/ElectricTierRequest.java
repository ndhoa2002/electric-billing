package com.example.electric_billing.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ElectricTierRequest {
    private int fromKwH;
    private int toKwH;
    private long pricePerKwH;
}
