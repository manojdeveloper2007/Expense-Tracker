package com.manoj.expensetracker.user.controller;

import com.manoj.expensetracker.user.model.User;
import com.manoj.expensetracker.user.service.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/user")
public class UserController {

    private final UserService service;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }

//    create multiple user
    @PostMapping(path = "/create/all")
    public ResponseEntity<List<User>> createUserAll(
            @RequestBody List<User> user
    ) {
        return ResponseEntity.ok(service.createUserAll(user));
    }

    @PostMapping(path = "/create")
    public ResponseEntity<User> createUser(
            @RequestBody User user
    ) {
        return ResponseEntity.ok(service.createUser(user));
    }

    @GetMapping
    public ResponseEntity<List<User>> getUser() {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.getUser());
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        try {
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.getUserById(id));
        }
        catch (BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<String> deleteuserById(@PathVariable Long id) {
        if (service.deleteUserById(id)) {
            return ResponseEntity.ok("User ID "+id+" deleted successfully");
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not exist");
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<User> updateUserById(@PathVariable Long id,@RequestBody User user) {
        try {
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.updateuserById(id,user));
        } catch (BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
