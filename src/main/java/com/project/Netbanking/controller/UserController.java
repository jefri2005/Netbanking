package com.project.Netbanking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.Netbanking.entity.User;
import com.project.Netbanking.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService service;  
    @PostMapping("/register")
    public String register(@RequestBody User user) {
    	 return service.register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        User u = service.login(user.getUsername(), user.getPassword());
        if(u!=null){
            return "Login Successful";
        }
        return "Invalid Username or Password";
    }
}