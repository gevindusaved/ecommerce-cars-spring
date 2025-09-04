package com.sasianet.ecm_cars.cars;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CarRepository extends JpaRepository<Car, Integer>  {
    List<Car> findAllByCarName(String carName);
    List<Car> findAllByBrand(String brand);
//    Optional<Car> findById(Integer carId);
    @Query("SELECT p from Car p WHERE "+
            "LOWER(p.carName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "+
            "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "+
            "LOWER(p.model) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "+
            "LOWER(p.variant) LIKE LOWER(CONCAT('%', :keyword, '%'))"
    )
    List<Car> searchCars(String keyword);


}
