package com.example.security_learning_demo.repo;

import com.example.security_learning_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {

    public User findByUsername(String username);
}
