package com.example.attendance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.attendance.entity.User;
import com.example.attendance.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public User register(@RequestBody User user){

        return userService.saveUser(user);

    }


    @PostMapping("/login")
    public String login(@RequestBody User user){

        return userService.login(
                user.getUsername(),
                user.getPassword()
        );

    }

}