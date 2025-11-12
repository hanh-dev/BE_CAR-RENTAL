package com.carrental.car_rental_api.repository;

import java.util.Optional;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.carrental.car_rental_api.entity.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    // Find by license plate
    Optional<Car> findByLicensePlate(String licensePlate);

    // Find by status
    List<Car> findByStatus(Car.CarStatus status);

    // Find by category
    Page<Car> findByCategoryId(Long categoryId, Pageable pageable);

    @Query("SELECT c FROM Car c WHERE " +
           "(:brand IS NULL OR LOWER(c.brand) LIKE LOWER(CONCAT('%', :brand, '%'))) AND " +
           "(:model IS NULL OR LOWER(c.model) LIKE LOWER(CONCAT('%', :model, '%'))) AND " +
           "(:categoryId IS NULL OR c.category.id = :categoryId) AND " +
           "(:transmission IS NULL OR c.transmission = :transmission) AND " +
           "(:minPrice IS NULL OR c.dailyRate >= :minPrice) AND " +
           "(:maxPrice IS NULL OR c.dailyRate <= :maxPrice) AND " +
           "(:status IS NULL OR c.status = :status)")
    Page<Car> searchCars(
    @Param("brand") String brand,
    @Param("model") String model,
    @Param("categoryId") Long categoryId,
    @Param("transmission") Car.Transmission transmission,
    @Param("minPrice") BigDecimal minPrice,
    @Param("maxPrice") BigDecimal maxPrice,
    @Param("status") Car.CarStatus status,
    Pageable pageable
    );

    // Check if license plate exists
    boolean existsByLicensePlate(String licensePlate);
}
