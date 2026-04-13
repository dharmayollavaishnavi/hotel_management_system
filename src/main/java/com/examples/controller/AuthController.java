package com.examples.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

import com.examples.entity.AdminEntity;
import com.examples.entity.WorkerEntity;   // ===== LATEST CHANGE =====
import com.examples.services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service)
    {
        this.service = service;
    }
    
    //admin register
    @PostMapping("/register/admin")
    public String registerAdmin(@RequestBody AdminEntity admin)
    {
        return service.registerAdmin(admin);
    }

    //worker register
    @PostMapping("/register/worker")
    public String registerWorker(@RequestBody WorkerEntity worker)
    {
        return service.registerWorker(worker);
    }

    //admin and worker login
    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Map<String,String> request)
    {
        return service.login(request);
    }
}