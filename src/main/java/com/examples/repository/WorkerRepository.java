package com.examples.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.entity.WorkerEntity;

public interface WorkerRepository extends JpaRepository<WorkerEntity,Long>{}
