package com.carrental.car_rental_api.repository;

import com.carrental.car_rental_api.entity.CarCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarCategoryRepository extends JpaRepository<CarCategory, Long> {
    
    Optional<CarCategory> findByName(String name);
    
    boolean existsByName(String name);
}