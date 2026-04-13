package com.examples.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examples.entity.MenuEntity;
import com.examples.entity.OrderEntity;
import com.examples.entity.OrderItemEntity;
import com.examples.entity.UserEntity;
import com.examples.repository.MenuRepository;
import com.examples.repository.OrderRepository;
import com.examples.repository.UserRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final MenuRepository menuRepo;
    private final UserRepository userRepo;

    public OrderService(
            OrderRepository orderRepo,
            MenuRepository menuRepo,
            UserRepository userRepo){

        this.orderRepo = orderRepo;
        this.menuRepo = menuRepo;
        this.userRepo = userRepo;
    }
//order creation and bill calculation-for admin/workers to ensure bill accuracy and proper 
    //linking of order items to menu records.”

    public OrderEntity createOrder(OrderEntity order)
    {
    	order.setStatus("PLACED");

        double finalBill = 0;

        for(OrderItemEntity item : order.getItems())
        {
        	item.setOrder(order);

            MenuEntity menu =menuRepo.findById(item.getMenu().getId())
                    .orElseThrow(() ->new RuntimeException("Menu not found"));
            
            item.setMenu(menu);

            double itemTotal =menu.getPrice() * item.getQuantity();

            item.setTotalPrice(itemTotal);

            finalBill += itemTotal;
        }

        // set final bill
        order.setFinalBill(finalBill);

        return orderRepo.save(order);
    }

    // customer can view total bill using order id
    public double getBill(Long orderId)
    {
       OrderEntity order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return order.getFinalBill();
    }
    //get all orders that are assigned to specific worker
    public List<OrderEntity> getMyOrders(String username)
    {
        UserEntity worker =userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        return orderRepo.findByWorker(worker);
    }
    //worker updating the order using order id-PLACED → PREPARING → DELIVERED → CANCELLED
    public OrderEntity updateStatus(Long orderId, String status){
        OrderEntity order = orderRepo.findById(orderId)
                .orElseThrow(() ->new RuntimeException("Order not found"));

        order.setStatus(status);

        return orderRepo.save(order);
    }
}