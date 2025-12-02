package com.example.security_learning_demo.controller;

import com.example.security_learning_demo.model.Stundent;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Stundent> stundentList = new ArrayList<>(
            List.of(new Stundent(1, "Shinos", "Java"),
                    new Stundent(2, "James", "C++"),
                    new Stundent(3, "Alex", "Devops")
            ));

    @GetMapping("students")
    public List<Stundent> getStundents() {
        return stundentList;
    }

    @GetMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("students")
    public void addStudent(@RequestBody Stundent stundent){
        stundentList.add(stundent);
    }

}
