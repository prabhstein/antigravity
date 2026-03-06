package com.example.webapp.service;

import com.example.webapp.domain.User;
import com.example.webapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerNewUserClass(String username, String password) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists!");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setLoginType("LOCAL");
        userRepository.save(user);
    }
    
    public void processOAuthPostLogin(String username) {
        Optional<User> existUser = userRepository.findByUsername(username);
        if(!existUser.isPresent()){
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setLoginType("GOOGLE");
            userRepository.save(newUser);
        }
    }
}
