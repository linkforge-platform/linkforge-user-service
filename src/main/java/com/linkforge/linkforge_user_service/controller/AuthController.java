package com.linkforge.linkforge_user_service.controller;


import com.linkforge.linkforge_user_service.dto.request.RegisterRequest;
import com.linkforge.linkforge_user_service.dto.response.RegisterResponse;
import com.linkforge.linkforge_user_service.dto.response.UserResponse;
import com.linkforge.linkforge_user_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController (AuthService authService){
        this.authService=authService;
    }



    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request
    ){
        RegisterResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID userId){
        UserResponse response = authService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

}
