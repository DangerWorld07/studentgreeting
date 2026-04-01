package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class StudentContorller {
    @GetMapping("/student")
    public String getStudent(){
        return "Hello Student";
    }
}
