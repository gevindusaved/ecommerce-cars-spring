package com.sasianet.ecm_cars.cars;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CarService {
    public LocalDateTime rightNowDateTime() {
        return LocalDateTime.now();
    }

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository){
        this.carRepository = carRepository;
    }

    public String addCar(Car car) {
        car.setDateCreated(rightNowDateTime());
        carRepository.save(car);

        return "Car added successfully!";
    }


    public List<Car> searchCars(String keyword){
        System.out.println(keyword);
        return carRepository.searchCars(keyword);
//        try {
//            Integer id = Integer.parseInt(query);
//            Car car = getCarById(id);
//            return car != null ? List.of(car) : List.of();
//        } catch (NumberFormatException e) {
//            Set<Car> results = new HashSet<>();
//            results.addAll(getCarsByName(query));
//            results.addAll(getCarsByBrand(query));
//            return new ArrayList<>(results);
//        }

    }

    public Car getCarById(Integer carId) {
        return carRepository.findById(carId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found"));

    }

    public List<Car> getCarsByName(String carName) {
        return carRepository.findAllByCarName(carName);
    }

    public List<Car> getCarsByBrand(String brand) {
        return carRepository.findAllByBrand(brand);
    }
}
