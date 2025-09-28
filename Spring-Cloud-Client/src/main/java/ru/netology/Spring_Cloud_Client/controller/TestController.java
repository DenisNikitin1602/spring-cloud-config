package ru.netology.Spring_Cloud_Client.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Value("${profile.status}")
    private String profileStatus;

    @GetMapping("/status")
    public String status() {
        return "Profile: " + profileStatus;
    }
}

