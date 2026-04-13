package com.examples.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.entity.OrderEntity;
import com.examples.entity.UserEntity;

public interface OrderRepository extends JpaRepository<OrderEntity,Long>
{
    //find all orders for a given worker
    List<OrderEntity> findByWorker(UserEntity worker);

}