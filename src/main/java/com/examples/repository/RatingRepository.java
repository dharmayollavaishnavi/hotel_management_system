package com.examples.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examples.entity.RatingEntity;
import com.examples.entity.OrderEntity;

public interface RatingRepository extends JpaRepository<RatingEntity,Long>
{
    // one rating per order
    RatingEntity findByOrder(OrderEntity order);
}