package com.devsuperior.demo.services;


import com.devsuperior.demo.entities.User;
import com.devsuperior.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository){
        this.userRepository =userRepository;
    }



    public User save (User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User entity = user;
        userRepository.save(entity);
        return entity;
    }




}
