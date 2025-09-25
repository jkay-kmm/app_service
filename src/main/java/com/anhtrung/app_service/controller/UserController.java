package com.anhtrung.app_service.controller;

import com.anhtrung.app_service.dto.request.UserCreationRequest;
import com.anhtrung.app_service.entity.User;
import com.anhtrung.app_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/users")
    User createUser(@RequestBody UserCreationRequest request) {
       return userService.createUser(request);
    }
}
