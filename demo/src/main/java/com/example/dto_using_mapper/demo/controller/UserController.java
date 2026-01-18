package com.example.dto_using_mapper.demo.controller;

import com.example.dto_using_mapper.demo.entity.UserResponse;
import com.example.dto_using_mapper.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dto")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public UserResponse getUserbyId(@PathVariable Long id){
        return userService.getUserById(id);
    }
}
