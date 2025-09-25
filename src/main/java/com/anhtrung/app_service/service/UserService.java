package com.anhtrung.app_service.service;

import com.anhtrung.app_service.dto.request.UserCreationRequest;
import com.anhtrung.app_service.entity.User;
import com.anhtrung.app_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public User createUser(UserCreationRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setFirstname(request.getFirstName());
        user.setLastname(request.getLastName());
        user.setDob(request.getDob());
         return  userRepository.save(user);

    }
}
