package com.example.electric_billing.request;

public class ElectricHistoryRequest {
    private String month;
    private int kwh;

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public int getKwh() {
        return kwh;
    }

    public void setKwh(int kwh) {
        this.kwh = kwh;
    }
}
