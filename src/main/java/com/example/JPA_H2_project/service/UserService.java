package com.example.JPA_H2_project.service;


import com.example.JPA_H2_project.entity.User;
import com.example.JPA_H2_project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
// implementar createUser e getAllUsers

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(final User user){
        return userRepository.save(user); //abstracao jpa -> sql query
    }

    public List<User> getAllUsers(){
        return userRepository.findAll(); //abstracao jpa -> sql query
    }

}
