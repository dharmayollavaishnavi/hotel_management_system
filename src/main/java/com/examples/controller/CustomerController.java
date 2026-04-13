package com.examples.controller;

import org.springframework.web.bind.annotation.*;
import com.examples.entity.OrderEntity;
import com.examples.services.OrderService;
import java.util.List;
import com.examples.entity.MenuEntity;
import com.examples.services.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final OrderService orderService;
    private final CustomerService customerService; 

    public CustomerController(OrderService orderService, CustomerService customerService) 
    {
        this.orderService = orderService;
        this.customerService = customerService;
    }
    
    //customer views menu
    @GetMapping("/menu")
    public List<MenuEntity> getMenu() {
        return customerService.getMenu();  
    }
 
    //customer places order
    @PostMapping("/order")
    public OrderEntity createOrder(@RequestBody OrderEntity order) {
        return orderService.createOrder(order);
    }
 
    //customer gets bill
    @GetMapping("/bill/{orderId}")
    public double getBill(@PathVariable Long orderId) {
        return orderService.getBill(orderId);
    }
}