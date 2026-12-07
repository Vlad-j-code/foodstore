package com.shop.foodstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shop.foodstore.entity.Order;

@Repository 
public interface OrderRepository extends JpaRepository<Order, Long> {

}
