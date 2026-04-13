package com.examples.entity;

import jakarta.persistence.*;

@Entity
public class RatingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int foodRating;
    private int serviceRating;

    //many ratings--one order, order_id and worker_id are fk in rating table.
    @ManyToOne
    private OrderEntity order;

    //many ratings--one worker, one worker can deliver multiple orders, so he can get multiple ratings.
    @ManyToOne
    private UserEntity worker;
    
    public Long getId() {
        return id;
    }

    public int getFoodRating() {
        return foodRating;
    }

    public void setFoodRating(int foodRating) {
        this.foodRating = foodRating;
    }

    public int getServiceRating() {
        return serviceRating;
    }

    public void setServiceRating(int serviceRating) {
        this.serviceRating = serviceRating;
    }

    public OrderEntity getOrder() {
        return order;
    }

    public void setOrder(OrderEntity order) {
        this.order = order;
    }

    public UserEntity getWorker() {
        return worker;
    }

    public void setWorker(UserEntity worker) {
        this.worker = worker;
    }
}