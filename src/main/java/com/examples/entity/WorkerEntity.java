package com.examples.entity;

import jakarta.persistence.Entity;

@Entity
public class WorkerEntity extends UserEntity {

    public WorkerEntity(){

        setRole("ROLE_WORKER");
    }
}