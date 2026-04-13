package com.examples.entity;

import jakarta.persistence.Entity;

@Entity
public class AdminEntity extends UserEntity {

    public AdminEntity(){

        setRole("ROLE_ADMIN");
    }
}
