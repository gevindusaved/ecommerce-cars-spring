package com.sasianet.ecm_cars.users;

import com.sasianet.ecm_cars.cars.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    List<User> findAllByFullName(String fullName);
}
