package com.example.crud.with.auth.Service;

import com.example.crud.with.auth.DTO.UserDto;
import com.example.crud.with.auth.Entity.User;
import com.example.crud.with.auth.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;


    public void createUser( UserDto dto){
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

       userRepo.save(user);

    }

    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

    public Optional<User> getUserByUser(User user){
        return userRepo.findByUserName(user.getUserName());
    }
    public void updateUser(UserDto dto){
        User user =userRepo.findByUserName(dto.getUserName()).orElseThrow();
        if(dto.getUserName() != null) {
            user.setUserName(dto.getUserName());
        }

            if(dto.getEmail() != null) {

                user.setEmail(dto.getEmail());
            }
        if(dto.getName() != null) {
            user.setName(dto.getName());
        }
        if(dto.getPassword()!= null) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        userRepo.save(user);
    }

}
