package com.example.jpa.controller;

import com.example.jpa.mode.AuthenticationResponse;
import com.example.jpa.mode.User;
import com.example.jpa.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Authenticationcontroller {
    private final AuthenticationService authenticationService;

    public Authenticationcontroller(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody User user) {

        return ResponseEntity.ok(authenticationService.register(user));


    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody User user) {
        return ResponseEntity.ok(authenticationService.authentication(user));

    }


}
