package com.examples.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examples.entity.AttendanceEntity;
import com.examples.entity.MenuEntity;
import com.examples.entity.OrderEntity;
import com.examples.entity.UserEntity;
import com.examples.repository.AttendanceRepository;
import com.examples.repository.MenuRepository;
import com.examples.repository.OrderRepository;
import com.examples.repository.UserRepository;

@Service
public class AdminService {

    private final MenuRepository menuRepo;
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final AttendanceRepository attendanceRepo;


    public AdminService(
            MenuRepository menuRepo,
            OrderRepository orderRepo,
            UserRepository userRepo,
            AttendanceRepository attendanceRepo)
    {
        this.menuRepo = menuRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.attendanceRepo = attendanceRepo;
    }
    //admin adds menu
    public MenuEntity addMenu(MenuEntity menu)
    {
        return menuRepo.save(menu);
    }
    //admin updates menu
    public MenuEntity updateMenu(Long id, MenuEntity menu)
    {
        MenuEntity old =menuRepo.findById(id)
            .orElseThrow(() ->new RuntimeException("Menu not found"));

        old.setName(menu.getName());

        old.setPrice(menu.getPrice());

        return menuRepo.save(old);
    }
    //admin deletes menu
    public String deleteMenu(Long id)
    {
        menuRepo.deleteById(id);
        return "MENU DELETED";
    }
    // get list of menu items
    public List<MenuEntity> getAllMenu()
    {
        return menuRepo.findAll();
    }

    // admin assigning order to PRESENT worker
    public OrderEntity assignOrder(Long orderId, Long workerId)
    {

        OrderEntity order = orderRepo.findById(orderId)
                .orElseThrow(() ->new RuntimeException("Order not found"));

        UserEntity worker =userRepo.findById(workerId)
                .orElseThrow(() ->new RuntimeException( "Worker not found"));

        AttendanceEntity attendance =attendanceRepo.findByUserAndDate( worker,  LocalDate.now());

        if(attendance == null || attendance.getLoginTime() == null)
        {
            throw new RuntimeException("Worker not punched in");
        }
       
        order.setWorker(worker);

        return orderRepo.save(order);
    }
    //fetch all orders from db which are placed by the customers
    public List<OrderEntity> getAllOrders()
    {
        return orderRepo.findAll();
    }
}