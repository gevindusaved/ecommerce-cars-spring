package com.sasianet.ecm_cars.users;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class UserService {
    public LocalDateTime rightNowDateTime() {
        return LocalDateTime.now();
    }
    private final UserRepository userRepository;
    private final LoginRepository loginRepository;

    public UserService(UserRepository userRepository, LoginRepository loginRepository) {
        this.userRepository = userRepository;
        this.loginRepository = loginRepository;
    }

    public List<User> searchUsers(String query) {
        try {
            User user = getUserById(query);
            return user != null ? List.of(user) : List.of();
        } catch (NumberFormatException e) {
            Set<User> results = new HashSet<>();
            results.addAll(getUsersByFullName(query));
            return new ArrayList<>(results);
        }
    }
    public User getUserById(String userName) {
        return userRepository.findById(userName).orElse(null);
    }

    public List<User>getUsersByFullName(String fullName) {
        return userRepository.findAllByFullName(fullName);
    }

    public String addUser(User user) {
        user.setUserCreated(rightNowDateTime());
        userRepository.save(user);

        return "User added successfully!";
    }

    public Object authentication(User user) {
        User existingUser = userRepository.findById(user.getUserName()).orElse(null);

        if (existingUser == null || !existingUser.getPassword().equals(user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid credentials"));
        }

        Login loginRecord = new Login();
        loginRecord.setUserName(existingUser.getUserName());
        loginRecord.setLoginTime(rightNowDateTime());
        loginRecord.setLogoutTime(null); // Optional: explicitly set logoutTime to null

        loginRepository.save(loginRecord);

        return ResponseEntity.ok(Map.of("username", existingUser.getUserName()));
    }




}
