package com.basic.other.Other.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
public class MyController {

    // Matched this to your Security Config permitAll()
    @GetMapping("/api/public")
    public String getPublic(){
        return "Hello World - This is Public";
    }

    @GetMapping("/api/admin")
    public String getAdminMessage(){
        return "Hello Admin - You have a valid JWT with the ADMIN role";
    }

}