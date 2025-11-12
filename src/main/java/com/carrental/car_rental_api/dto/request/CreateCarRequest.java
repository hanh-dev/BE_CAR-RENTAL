package com.carrental.car_rental_api.dto.request;

import com.carrental.car_rental_api.entity.Car;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCarRequest {
    
    @NotBlank(message = "Brand is required")
    @Size(max = 100, message = "Brand must not exceed 100 characters")
    private String brand;
    
    @NotBlank(message = "Model is required")
    @Size(max = 100, message = "Model must not exceed 100 characters")
    private String model;
    
    @NotNull(message = "Year is required")
    @Min(value = 1900, message = "Year must be after 1900")
    @Max(value = 2100, message = "Year must be before 2100")
    private Integer year;
    
    private String color;
    
    @NotBlank(message = "License plate is required")
    private String licensePlate;
    
    private String vinNumber;
    
    @NotNull(message = "Category ID is required")
    private Long categoryId;
    
    @NotNull(message = "Transmission is required")
    private Car.Transmission transmission;
    
    @NotNull(message = "Fuel type is required")
    private Car.FuelType fuelType;
    
    @NotNull(message = "Seats is required")
    @Min(value = 1, message = "Seats must be at least 1")
    private Integer seats;
    
    @NotNull(message = "Doors is required")
    @Min(value = 2, message = "Doors must be at least 2")
    private Integer doors;
    
    private Integer suitcases;
    
    @NotNull(message = "Daily rate is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Daily rate must be greater than 0")
    private BigDecimal dailyRate;
    
    private BigDecimal mileage;
    
    private String description;
    
    private String imageUrl;
}