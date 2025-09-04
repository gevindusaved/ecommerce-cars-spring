package com.sasianet.ecm_cars.users;

import com.sasianet.ecm_cars.cars.Car;
import com.sasianet.ecm_cars.cars.CarRepository;
import com.sasianet.ecm_cars.cars.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
@RestController
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/users/search/{query}")
    public List<User> searchUsers(@PathVariable String query) {
        return userService.searchUsers(query);
    }

    @PostMapping("/auth/signup")
    public String addUser(@RequestBody User user) {
        return userService.addUser(user);
    }
    @PostMapping("/auth/signin")
    public ResponseEntity<?> authUser(@RequestBody User user) {
        return (ResponseEntity<?>) userService.authentication(user);
    }
}
