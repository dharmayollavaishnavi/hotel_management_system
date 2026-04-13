package com.examples.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.examples.entity.AttendanceEntity;
import com.examples.entity.OrderEntity;
import com.examples.services.AttendanceService;
import com.examples.services.OrderService;

@RestController
@RequestMapping("/worker")
public class WorkerController {

    private final AttendanceService attendanceService;
    private final OrderService orderService;

    public WorkerController(AttendanceService attendanceService, OrderService orderService)
    {
        this.attendanceService = attendanceService;
        this.orderService = orderService;
    }

    // worker PUNCH IN 
    @PostMapping("/punchin")
    public AttendanceEntity punchIn(Principal principal)
    {
        return attendanceService.punchIn(principal.getName());
    }

    // worker PUNCH OUT 
    @PutMapping("/punchout")
    public AttendanceEntity punchOut(@RequestParam Long id)
    {
        return attendanceService.punchOut(id);
    }

    // worker viewing their attendance 
    @GetMapping("/attendance")
    public List<AttendanceEntity> myAttendance(Principal principal)
    {
        return attendanceService.myAttendance(principal.getName());
    }
    
    // worker can see total bill inside order response
    @GetMapping("/orders")
    public List<OrderEntity> myOrders(Principal principal)
    {
        return orderService.getMyOrders(principal.getName());
    }

    //worker updating the order status
    @PutMapping("/order-status")
    public OrderEntity updateStatus(@RequestParam Long orderId, @RequestParam String status)
    {
        return orderService.updateStatus(orderId, status);
    }
}