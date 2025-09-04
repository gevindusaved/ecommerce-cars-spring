package com.sasianet.ecm_cars.cart;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
@RestController
public class CartController {
    private final CartService cartService;
    private final CartRepository cartRepository;

    public CartController(CartService cartService, CartRepository cartRepository) {
        this.cartService = cartService;
        this.cartRepository = cartRepository;
    }

    @GetMapping("/cart")
    public ResponseEntity<List<Cart>> getCarts() {
        return new ResponseEntity<>(cartService.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/cart/{username}")
    public ResponseEntity<List<Map<String, Object>>> getCarts(@PathVariable String username) {
        List<Map<String, Object>> cart = null;
        try {
            cart = cartService.sendData(username);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (cart != null) {
            return new ResponseEntity<List<Map<String, Object>>>((List<Map<String, Object>>) cart, HttpStatus.OK);
        } else {
            return new ResponseEntity<List<Map<String, Object>>>((List<Map<String, Object>>) cart, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/cart")
    public ResponseEntity<?> addCart(@RequestBody Cart cart) {
        try {
            String cart1 = cartService.addCart(cart);
            return new ResponseEntity<>(cart1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
