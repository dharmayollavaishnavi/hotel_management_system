package com.examples.services;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.examples.config.JwtUtil;
import com.examples.entity.AdminEntity;
import com.examples.entity.WorkerEntity;
import com.examples.entity.UserEntity;
import com.examples.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository repo;
    private final JwtUtil jwtUtil;

    public AuthService(
            UserRepository repo,
            JwtUtil jwtUtil)
    {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
    }

    // ADMIN REGISTER
    public String registerAdmin(AdminEntity admin)
    {
        if(repo.findByRole("ROLE_ADMIN") != null)
        {
            return "Admin exists";
        }

        admin.setRole("ROLE_ADMIN");

        repo.save(admin);

        return "Admin created";
    }

    // WORKER REGISTER
    public String registerWorker(WorkerEntity worker)
    {
        if(repo.findByUsername(worker.getUsername()).isPresent())
        {
            return "Username exists";
        }

        worker.setRole("ROLE_WORKER");

        repo.save(worker);

        return "Worker registered";
    }

    // LOGIN
    public Map<String,String> login(Map<String,String> request)
    {
        UserEntity user =repo.findByUsername(request.get("username"))
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if(!request.get("password").equals(user.getPassword()))
        {
            throw new RuntimeException("Invalid credentials");
        }

        String token =jwtUtil.generateToken( user.getUsername(),  user.getRole());

        return Map.of( "token", token, "role", user.getRole());
    }
}