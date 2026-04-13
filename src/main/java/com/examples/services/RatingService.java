package com.examples.services;

import org.springframework.stereotype.Service;

import com.examples.entity.OrderEntity;
import com.examples.entity.RatingEntity;
import com.examples.entity.UserEntity;
import com.examples.repository.OrderRepository;
import com.examples.repository.RatingRepository;

@Service
public class RatingService {

    private final RatingRepository ratingRepo;
    private final OrderRepository orderRepo;

    public RatingService(
            RatingRepository ratingRepo,
            OrderRepository orderRepo)
    {
        this.ratingRepo = ratingRepo;
        this.orderRepo = orderRepo;
    }

    // customer gives rating using orderId
    public RatingEntity giveRating(Long orderId, RatingEntity rating){

        OrderEntity order =orderRepo.findById(orderId)
                .orElseThrow(() ->new RuntimeException("Order not found"));

        // Check if order is already rated
        if(ratingRepo.findByOrder(order) != null)
        {
            throw new RuntimeException("Rating already given");
        }

        rating.setOrder(order);

        // link rating to worker
        UserEntity worker =order.getWorker();

        rating.setWorker(worker);

        return ratingRepo.save(rating);
    }
}