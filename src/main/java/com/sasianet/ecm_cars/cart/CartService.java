package com.sasianet.ecm_cars.cart;

import com.sasianet.ecm_cars.cars.Car;
import com.sasianet.ecm_cars.cars.CarRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CarRepository carRepository;

    public CartService(CartRepository cartRepository, CarRepository carRepository){
        this.cartRepository = cartRepository;
        this.carRepository = carRepository;
    }

    public LocalDateTime rightNowDateTime() {
        return LocalDateTime.now();
    }

    public String addCart(Cart cart) throws IOException{
        cart.setCartPutTime(rightNowDateTime());
        System.out.printf("Cart ID: %s%n", cart.getCartId()); // Fixed print format
        cartRepository.save(cart);
        return "Car added successfully!";
    }

    public List<Map<String, Object>> sendData(String username) throws IOException {
        List<Map<String, Object>> dataPackets = new ArrayList<>();
        List<Cart> carts = cartRepository.findByUserName(username);

        for (Cart cart1 : carts) {
            if (!cart1.getUserName().equals(username)) {
                continue;
            }
            Optional<Car> matchedCar = carRepository.findById(cart1.getCarId());

            if (matchedCar.isEmpty()) {
                System.out.println("Car not found for ID: " + cart1.getCarId());
                continue;
            }

            Car car1 = matchedCar.get();
            System.out.println("Car found: " + car1.getCarName());

            Map<String, Object> packet = new HashMap<>();
            packet.put("cartId", cart1.getCartId());
            packet.put("carId", car1.getCarId());
            packet.put("userName", username);
            packet.put("carName", car1.getCarName());
            packet.put("putTime", cart1.getCartPutTime());
            dataPackets.add(packet);
        }
        return dataPackets;
    }

    public List<Cart> getAllProducts() {
        return cartRepository.findAll();
    }
}
