package com.sasianet.ecm_cars.cars;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "car")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer carId;

    private String vin;
    private String carName;
    private boolean sold;
    private String brand;
    private String model;
    private String variant;
    private String fuelType;
    private String transmission;
    private String bodyType;
    private String color;
    private String linkImage;

    private LocalDate manufactureDate;
    private LocalDate registrationDate;
    private LocalDateTime dateCreated;

    private int engineCapacity;
    private int horsepower;
    private double mileage;

    private int odometerReading;
    private boolean isNew;
    private String condition;
    private double price;

    private String insuranceNumber;
    private LocalDate insuranceExpiry;

}
