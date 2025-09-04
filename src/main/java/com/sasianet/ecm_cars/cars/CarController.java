package com.sasianet.ecm_cars.cars;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
@RestController
public class CarController {

    private final CarService carService;
    private final CarRepository carRepository;

    public CarController(CarService carService, CarRepository carRepository) {
        this.carService = carService;
        this.carRepository = carRepository;
    }

    @GetMapping("/cars")
    public ResponseEntity<List<Car>> getCars() {
        return new ResponseEntity<>(carRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping("/cars/search")
    public ResponseEntity<List<Car>> searchProducts(@RequestParam String keyword){
        List<Car> cars = carService.searchCars(keyword);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

//    @GetMapping("/cars/search/{query}")
//    public ResponseEntity<List<Car>> searchCars(@PathVariable String query) throws IOException {
//        List<Car> car = carService.searchCars(query);
//        if (car != null) {
//            return new ResponseEntity<>(car, HttpStatus.OK);
//        } else {
//            return new ResponseEntity<>(car, HttpStatus.NOT_FOUND);
//        }
//    }

    @GetMapping("/cars/{id}")
    public Car getCarById(@PathVariable Integer id) {
        return carService.getCarById(id);
    }

    @PostMapping("/cars")
    public ResponseEntity<String> addCar(@RequestBody Car car) {
        carService.addCar(car);
        return ResponseEntity.status(HttpStatus.CREATED).body("Car added successfully!");
    }

}
