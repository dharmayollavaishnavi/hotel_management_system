package com.examples.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,Long>
{
    Optional<UserEntity> findByUsername(String username);
    
    //Returns all users with that role
    UserEntity findByRole(String role);
}