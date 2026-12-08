package com.example.JPA_H2_project.controller;


import com.example.JPA_H2_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.JPA_H2_project.entity.User;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")

/*
* TODO:
*   endpoint GET para pegar usuarios
*   endpoint POST para criar usuarios
* */


public class UserController {
    @Autowired
    private UserService userService;


    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);

    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();

    }
}
