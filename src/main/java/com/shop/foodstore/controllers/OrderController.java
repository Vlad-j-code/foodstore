package com.shop.foodstore.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.shop.foodstore.entity.User;
import com.shop.foodstore.service.OrderService;
import com.shop.foodstore.service.UserService;

@Controller
public class OrderController {

    private final UserService userService;
    private final OrderService orderService;    

    public OrderController(UserService userService, OrderService orderService) {
        this.userService = userService;
        this.orderService = orderService;
    }

    @PostMapping("/orders/{orderNumber}/cancel")
    public String cancelOrder(
            @PathVariable String orderNumber,
            Authentication authentication) {

        User user = userService.findUserByEmail(authentication.getName());
        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        orderService.cancelOrder(orderNumber, user);

        return "redirect:/orders";
    }
    
}
