package com.example.crud.with.auth.Service;

import com.example.crud.with.auth.DTO.LoginRequest;
import com.example.crud.with.auth.Entity.User;
import com.example.crud.with.auth.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtFilterService jwtFilter;

    public String loginRequest( LoginRequest dto){

        User user=userRepo.findByUserName(dto.getUserName()).orElseThrow(()-> new RuntimeException("User not Found"));

        if(!(passwordEncoder.matches(dto.getPassword(), user.getPassword()))){

            throw new RuntimeException("Invalid password");

        }

        return jwtFilter.generateToken(user);

    }


}
