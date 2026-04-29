package com.example.appointment.booking.system.controller;

import com.example.appointment.booking.system.entity.User;
import com.example.appointment.booking.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        User user1 = userService.register(user);
        return user1;
    }
}
