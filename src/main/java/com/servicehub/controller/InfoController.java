package com.servicehub.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/api/v1/info")
    public Map<String, Object> getInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "OK");
        response.put("version", "1.0.0");
        response.put("message", "ServiceHub API operacional");
        return response;
    }
}