package com.sasianet.ecm_cars.cart;

import com.sasianet.ecm_cars.cars.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    List<Cart> findByUserName(String userName);
}e
