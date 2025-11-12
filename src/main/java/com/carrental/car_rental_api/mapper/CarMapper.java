package com.carrental.car_rental_api.mapper;

import com.carrental.car_rental_api.dto.request.CreateCarRequest;
import com.carrental.car_rental_api.dto.request.UpdateCarRequest;
import com.carrental.car_rental_api.dto.response.CarResponse;
import com.carrental.car_rental_api.entity.Car;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CarMapper {
    
    // Entity to Response DTO
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    CarResponse toResponse(Car car);
    
    // Create Request to Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "images", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Car toEntity(CreateCarRequest request);
    
    // Update Entity from Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "images", ignore = true)
    @Mapping(target = "licensePlate", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(UpdateCarRequest request, @MappingTarget Car car);
}