package com.servicehub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/api/v1/info")
    public String getInfo() {
        return "{\"status\":\"OK\"}";
    }
}