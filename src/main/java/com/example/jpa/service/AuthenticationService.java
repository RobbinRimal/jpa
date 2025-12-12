package com.example.jpa.service;

import com.example.jpa.mode.AuthenticationResponse;
import com.example.jpa.mode.User;
import com.example.jpa.repo.UserRepo;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthenticationService {
    private  final UserRepo userRepo;
    private  final PasswordEncoder passwordEncoder;
    private   final  JwtService jwtService;
    private  final AuthenticationManager authenticationManager;




    public AuthenticationService(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AuthenticationResponse register(User request){
        if(userRepo.findByUserName(request.getUsername()).isPresent()){
           // System.out.println("what's up");
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A user with this username already exists.");
        }

        User user=new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUserName(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user=userRepo.save(user);

        String token= jwtService.generateToken(user);
        return  new AuthenticationResponse(token);

    }
public AuthenticationResponse authentication(User request){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),request.getPassword()
                )
        );

        User user=userRepo.findByUserName(request.getUsername()).orElseThrow();
    System.out.println(user.toString());
        String token = jwtService.generateToken(user);
        return new AuthenticationResponse(token);

}



 }
