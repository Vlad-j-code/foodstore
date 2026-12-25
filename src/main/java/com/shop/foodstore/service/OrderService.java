package com.shop.foodstore.service;

import java.util.Map;

import com.shop.foodstore.entity.Order;
import com.shop.foodstore.entity.Product;
import com.shop.foodstore.entity.User;

public interface OrderService {
    
    public Order createOrder(User user, Map<Product, Integer> products);

    void updateOrderStatuses();

    void cancelOrder(String orderNumber, User user);

    public long calculateRemainingDeliveryDays(Order order);
    
}
