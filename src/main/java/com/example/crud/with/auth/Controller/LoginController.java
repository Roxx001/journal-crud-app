package com.example.crud.with.auth.Controller;

import com.example.crud.with.auth.DTO.LoginRequest;
import com.example.crud.with.auth.Service.LoginService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:3001")
public class LoginController {
    private final LoginService loginservice;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest dto){
        String token = loginservice.loginRequest(dto);
        return ResponseEntity.ok(Map.of("token", token));

    }


}
