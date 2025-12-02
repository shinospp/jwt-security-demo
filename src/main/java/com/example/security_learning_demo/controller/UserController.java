package com.example.security_learning_demo.controller;


import com.example.security_learning_demo.model.User;
import com.example.security_learning_demo.service.JwtService;
import com.example.security_learning_demo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpHeaders;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;


    @GetMapping("welcome")
    public String welcome(HttpServletRequest request, Authentication authentication) {
        return "Logged in as: " + authentication.getName() +
                " \n " + " Session ID: " + request.getSession().getId();
    }

    @PostMapping("register")
    public User register(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("login")
    public String login(@RequestBody User user) {

        Authentication authentication = authenticationManager.
                authenticate(new UsernamePasswordAuthenticationToken
                        (user.getUsername(), user.getPassword()));

        if (authentication.isAuthenticated())
            //return "SUCCESS";
            return jwtService.generateToken(user.getUsername());
        else
            return "FAIL";

    }


}
