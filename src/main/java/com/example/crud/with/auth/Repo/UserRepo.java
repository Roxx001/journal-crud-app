package com.example.crud.with.auth.Repo;


import com.example.crud.with.auth.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Long > {

    Optional<User>findByUserName(String username);
}
