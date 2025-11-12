package com.carrental.car_rental_api.dto.request;

import com.carrental.car_rental_api.entity.Car;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCarRequest {
    
    private String brand;
    private String model;
    
    @Min(value = 1900, message = "Year must be after 1900")
    private Integer year;
    
    private String color;
    private Long categoryId;
    private Car.Transmission transmission;
    private Car.FuelType fuelType;
    
    @Min(value = 1, message = "Seats must be at least 1")
    private Integer seats;
    
    @Min(value = 2, message = "Doors must be at least 2")
    private Integer doors;
    
    private Integer suitcases;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Daily rate must be greater than 0")
    private BigDecimal dailyRate;
    
    private BigDecimal mileage;
    private Car.CarStatus status;
    private String description;
    private String imageUrl;
}