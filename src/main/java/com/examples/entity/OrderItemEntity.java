package com.examples.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //many items---one order, creates a col called order_id(Fk) table with fk is owning side
    @ManyToOne
    @JsonIgnore
    private OrderEntity order;

    //many items in one menu, many order items can use same menu id if item is same menu item(eg:pizza)
    //here menu_id is FK in order item table, so we only need manytoone
    @ManyToOne
    private MenuEntity menu;
    
    private int quantity;
    private double totalPrice;

    public Long getId() {
        return id;
    }

    public MenuEntity getMenu() {
        return menu;
    }

    public void setMenu(MenuEntity menu) {
        this.menu = menu;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setOrder(OrderEntity order) {
        this.order = order;
    }
}