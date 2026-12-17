package com.brainstrommer.ecom_app.controller;
import com.brainstrommer.ecom_app.dto.UserRequest;
import com.brainstrommer.ecom_app.dto.UserResponse;
import com.brainstrommer.ecom_app.model.User;
import com.brainstrommer.ecom_app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getUsers());
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRequest user) {
        userService.createUser(user);
        return ResponseEntity.ok("user successfully created !");
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {

        return userService.getUserById(id)
                .map(user1 -> ResponseEntity.ok(user1))
                .orElseGet(() -> new ResponseEntity("requested user not found !", HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user)
                .map(user1 -> ResponseEntity.ok(user1))
                .orElseGet(() -> new ResponseEntity("requested user not exist to update", HttpStatus.NOT_FOUND));
    }
}
