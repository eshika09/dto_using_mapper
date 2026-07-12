package com.example.dto_using_mapper.demo.service;

import com.example.dto_using_mapper.demo.entity.Contact;
import com.example.dto_using_mapper.demo.entity.User;
import com.example.dto_using_mapper.demo.entity.UserResponse;
import com.example.dto_using_mapper.demo.mapper.UserMapper;
import com.example.dto_using_mapper.demo.repository.ContactRepository;
import com.example.dto_using_mapper.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private UserMapper userMapper;  // ✅ Use Spring’s injection

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        //Contact contact= contactRepository.findById(id).orElseThrow(()->new RuntimeException("Contact not found"));
       //return userMapper.mapUserAndContactToUserResponse(user, contact); // ✅ Return mapped DTO
        return userMapper.mapUsertoUserResponse(user);
    }


}
