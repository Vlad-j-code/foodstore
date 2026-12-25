package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Order;
import com.shop.foodstore.entity.Order.OrderStatus;
import com.shop.foodstore.entity.User;
import com.shop.foodstore.repository.OrderRepository;
import com.shop.foodstore.service.OrderService;
import com.shop.foodstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

@Controller
public class UserController {

    private final UserService userService;
    private final OrderRepository orderRepository;
    private final OrderService orderService;

    @Autowired
    public UserController(UserService userService, OrderRepository orderRepository, OrderService orderService) {
        this.userService = userService;
        this.orderRepository = orderRepository;
        this.orderService = orderService;
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
            User user = userService.findUserByEmail(email);
            model.addAttribute("user", user);
        }
        return "profile";
    }

    @GetMapping(value = "/profile/edit")
    public String editUserGet(Model model) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
            User user = userService.findUserByEmail(email);
            model.addAttribute("user", user);
        }
        return "edit";
    }

    @PostMapping(value = "/profile/edit")
    public String editUserPost(@Valid @ModelAttribute("user") User user) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
            userService.updateUser(user, email);
        }
        return "redirect:/profile";
    }

    @GetMapping("/orders")
    public String orders(Authentication authentication, Model model) {

        User user = userService.findUserByEmail(authentication.getName());
        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        List<Order> orders = orderRepository.findDistinctByUserOrderByCreatedAtDesc(user);

        Map<String, Long> remainingDeliveryDays = new HashMap<>();

        for (Order order : orders) {
            if (order.getOrderStatus() != OrderStatus.COMPLETED
                    && order.getOrderStatus() != OrderStatus.CANCELLED) {

                remainingDeliveryDays.put(
                        order.getOrderNumber(),
                        orderService.calculateRemainingDeliveryDays(order));
            }
        }

        model.addAttribute("orders", orders);
        model.addAttribute("remainingDeliveryDays", remainingDeliveryDays);

        return "orders";
    }
}
