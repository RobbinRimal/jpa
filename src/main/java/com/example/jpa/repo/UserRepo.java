package com.example.jpa.repo;

import com.example.jpa.mode.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer> {

        Optional<User> findByUserName(String userName);

}
