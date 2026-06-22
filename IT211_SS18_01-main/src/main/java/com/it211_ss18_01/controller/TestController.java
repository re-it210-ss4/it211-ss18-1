package com.it211_ss18_01.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public String hello(){
        return "JWT Authentication Success";
    }
}