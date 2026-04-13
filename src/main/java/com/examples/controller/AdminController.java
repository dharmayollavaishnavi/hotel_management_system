package com.examples.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.examples.entity.MenuEntity;
import com.examples.entity.OrderEntity;
import com.examples.services.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService)
    {

        this.adminService = adminService;
    }
    //admin adds menu
    @PostMapping("/menu")
    public MenuEntity addMenu(@RequestBody MenuEntity menu)
    {
        return adminService.addMenu(menu);
    }
    
    //admin updated menu
    @PutMapping("/menu/{id}")
    public MenuEntity updateMenu(@PathVariable Long id, @RequestBody MenuEntity menu)
    {
        return adminService.updateMenu(id,menu);
    }
 
    //admin deletes menu
    @DeleteMapping("/menu/{id}")
    public String deleteMenu(@PathVariable Long id)
    {
        return adminService.deleteMenu(id);
    }
   
    //admin views menu
    @GetMapping("/menu")
    public List<MenuEntity> getMenu(){

        return adminService.getAllMenu();
    }
    
    //admin assign order to worker
    @PutMapping("/assign-order")
    public OrderEntity assignOrder(@RequestParam Long orderId, @RequestParam Long workerId)
    {
        return adminService.assignOrder(orderId, workerId);
    }

    //admin views placed order
    @GetMapping("/orders")
    public List<OrderEntity> allOrders()
    {
        return adminService.getAllOrders();
    }

}