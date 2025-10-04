package com.userservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.userservice.model.User;

public interface UserServiceRepository extends JpaRepository<User, String>{
public Optional <User> findByUserId(String userId);
}
