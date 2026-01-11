package com.kevbook.perpustakaan.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "forward:/login.html";
    }
}

@RestController
class ApiInfoController {
    
    @GetMapping("/api")
    public Map<String, Object> apiInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("application", "KEVBOOK Library Management System");
        response.put("version", "1.0.0");
        response.put("status", "running");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("books", "/api/books");
        endpoints.put("members", "/api/members");
        endpoints.put("borrowings", "/api/borrowings");
        endpoints.put("h2-console", "/h2-console");
        
        response.put("endpoints", endpoints);
        
        Map<String, String> info = new HashMap<>();
        info.put("description", "REST API untuk sistem perpustakaan");
        info.put("database", "H2 In-Memory Database");
        info.put("framework", "Spring Boot 3.2.1");
        
        response.put("info", info);
        
        return response;
    }
}
