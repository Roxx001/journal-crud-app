package com.example.crud.with.auth.Controller;


import com.example.crud.with.auth.DTO.UserDto;
import com.example.crud.with.auth.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:3001")
public class UserController {
    private UserService userService;

    @PostMapping("/create/user")
    public ResponseEntity<?> createUser(@RequestBody  UserDto dto){
        userService.createUser(dto);
        return new ResponseEntity<>("Resource created", HttpStatus.CREATED);
    }
}
