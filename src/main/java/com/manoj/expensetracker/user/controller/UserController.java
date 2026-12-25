package com.manoj.expensetracker.user.controller;

import com.manoj.expensetracker.user.model.User;
import com.manoj.expensetracker.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
