package org.summer.request;

import org.summer.enums.FuelTypeEnum;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InsertFuelOfTheDayRequest {

    private String userId;
    private LocalDate day;
    private FuelTypeEnum fuelTypeEnum;
    private BigDecimal liters;

    public String getUserId() { return userId; }

    public void setUserId(String userId) { this.userId = userId; }

    public LocalDate getDay() { return day; }

    public void setDay(LocalDate day) { this.day = day; }

    public FuelTypeEnum getFuelTypeEnum() { return fuelTypeEnum; }

    public void setFuelTypeEnum(FuelTypeEnum fuelTypeEnum) { this.fuelTypeEnum = fuelTypeEnum; }

    public BigDecimal getLiters() { return liters; }

    public void setLiters(BigDecimal liters) { this.liters = liters; }

    public InsertFuelOfTheDayRequest(String userId, LocalDate day, FuelTypeEnum fuelTypeEnum, BigDecimal liters) {
        this.userId = userId;
        this.day = day;
        this.fuelTypeEnum = fuelTypeEnum;
        this.liters = liters;
    }

    public InsertFuelOfTheDayRequest() {}

}
