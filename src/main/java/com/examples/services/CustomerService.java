package com.examples.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examples.entity.MenuEntity;
import com.examples.entity.OrderEntity;
import com.examples.entity.OrderItemEntity;
import com.examples.repository.MenuRepository;
import com.examples.repository.OrderRepository;

@Service
public class CustomerService {

    private final MenuRepository menuRepo;
    private final OrderRepository orderRepo;

    public CustomerService(
            MenuRepository menuRepo,
            OrderRepository orderRepo)
    {
        this.menuRepo = menuRepo;
        this.orderRepo = orderRepo;
    }
   //customer placing order and bill calculation
    public OrderEntity placeOrder(OrderEntity order)
    {
        order.setStatus("PLACED");

        double finalBill = 0;

        for(OrderItemEntity item : order.getItems())
        {
            item.setOrder(order);
            
            MenuEntity menu = menuRepo.findById(item.getMenu().getId())
            		.orElseThrow(() -> new RuntimeException("Menu not found"));

            item.setMenu(menu);

            // calculate item total
            double itemTotal =menu.getPrice() * item.getQuantity();

            item.setTotalPrice(itemTotal);

            finalBill += itemTotal;
        }
        
        // final bill
        order.setFinalBill(finalBill);

        return orderRepo.save(order);
    }
    //customer viewing menu
    public List<MenuEntity> getMenu()
    {
        return menuRepo.findAll();
    }
   //customer viewing their order using order id
    public OrderEntity getOrder(Long id)
    {
        return orderRepo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }
}