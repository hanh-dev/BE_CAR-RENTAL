package com.carrental.car_rental_api.dto.response;

import com.carrental.car_rental_api.entity.Car;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarResponse {
    
    private Long id;
    private String brand;
    private String model;
    private Integer year;
    private String color;
    private String licensePlate;
    private String vinNumber;
    private Long categoryId;
    private String categoryName;
    private Car.Transmission transmission;
    private Car.FuelType fuelType;
    private Integer seats;
    private Integer doors;
    private Integer suitcases;
    private BigDecimal dailyRate;
    private BigDecimal mileage;
    private Car.CarStatus status;
    private String description;
    private String imageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
