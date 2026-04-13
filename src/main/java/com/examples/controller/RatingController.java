package com.examples.controller;

import org.springframework.web.bind.annotation.*;

import com.examples.entity.RatingEntity;
import com.examples.services.RatingService;

@RestController
@RequestMapping("/rating")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService)
    {
        this.ratingService = ratingService;
    }

    // rating by order id
    @PostMapping("/{orderId}")
    public RatingEntity giveRating(@PathVariable Long orderId, @RequestBody RatingEntity rating)
    {
        return ratingService.giveRating(orderId, rating);
    }
}