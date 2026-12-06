package com.servicehub.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/api/v1/info")
    public ResponseEntity> getInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }
}
