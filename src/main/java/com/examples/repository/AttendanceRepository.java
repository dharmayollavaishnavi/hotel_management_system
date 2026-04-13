package com.examples.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.entity.AttendanceEntity;
import com.examples.entity.UserEntity;

public interface AttendanceRepository extends JpaRepository<AttendanceEntity,Long>{

    // check already punched in
    AttendanceEntity findByUserAndDate(UserEntity user, LocalDate date);

    // view worker attendance
    List<AttendanceEntity> findByUser(UserEntity user);
}