package com.shop.foodstore.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shop.foodstore.entity.Order;
import com.shop.foodstore.entity.Order.OrderStatus;
import com.shop.foodstore.entity.User;

@Repository 
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findFirstByUserOrderByCreatedAtDesc(User user);
    
    @EntityGraph(attributePaths = "orderItems")
    Optional<Order> findByOrderNumberAndUser(String orderNumber, User user);

    @EntityGraph(attributePaths = "orderItems")
    List<Order> findDistinctByUserOrderByCreatedAtDesc(User user);

    List<Order> findByOrderStatusIn(Collection<OrderStatus> statuses);

}
