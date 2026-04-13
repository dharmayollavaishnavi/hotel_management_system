package com.examples.services;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examples.entity.AttendanceEntity;
import com.examples.entity.UserEntity;
import com.examples.repository.AttendanceRepository;
import com.examples.repository.UserRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final UserRepository userRepo;

    private final LocalTime START_TIME = LocalTime.of(9,0);

    public AttendanceService(
            AttendanceRepository attendanceRepo,
            UserRepository userRepo)
    {
        this.attendanceRepo = attendanceRepo;
        this.userRepo = userRepo;
    }
   // worker punch in
    public AttendanceEntity punchIn(String username)
    {
        UserEntity user =userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        LocalDate today = LocalDate.now();

        AttendanceEntity existing = attendanceRepo.findByUserAndDate( user, today);

        if(existing != null)
        {
            throw new RuntimeException("Already punched in today");
        }

        AttendanceEntity attendance =new AttendanceEntity();

        attendance.setUser(user);

        attendance.setDate(today);

        attendance.setLoginTime(LocalTime.now());

        if(LocalTime.now().isAfter(START_TIME))
        {
            attendance.setStatus("LATE");
        }
        else
        {
            attendance.setStatus("PRESENT");
        }

        return attendanceRepo.save(attendance);
    }
    // worker punch out
    public AttendanceEntity punchOut(Long id)
    {
        AttendanceEntity attendance = attendanceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        LocalTime logoutTime = LocalTime.now();

        attendance.setLogoutTime(logoutTime);

        long hours =Duration.between(attendance.getLoginTime(),  logoutTime).toHours();

        attendance.setWorkingHours(hours);

        if(hours < 9)
        {
            attendance.setStatus("HALF_DAY");
        }

        return attendanceRepo.save(attendance);
    }
    // worker viewing their attandance
    public List<AttendanceEntity> myAttendance( String username){

        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        return attendanceRepo.findByUser(user);
    }
}