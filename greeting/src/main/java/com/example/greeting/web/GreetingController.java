package com.example.greeting.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @GetMapping(path = "/greeting", version = "1")
    public String greet() {
        return "Hello, Spring!";
    }

}
