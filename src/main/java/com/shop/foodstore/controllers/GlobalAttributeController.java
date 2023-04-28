package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.entity.User;
import com.shop.foodstore.service.ShoppingCartService;
import com.shop.foodstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Map;

@ControllerAdvice
public class GlobalAttributeController {

    private final ShoppingCartService shoppingCartService;

    private final UserService userService;

    @Autowired
    public GlobalAttributeController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @ModelAttribute("globalCartSize")
    public int globalCartSize() {
        return shoppingCartService.getProductsInCart().size();
    }

    @ModelAttribute("globalCart")
    public Map<Product, Integer> globalCartProducts() {
        return shoppingCartService.getProductsInCart();
    }

    @ModelAttribute("globalUserCalories")
    public long globalUserCalories() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String email = ((UserDetails) principal).getUsername();
            User user = userService.findUserByEmail(email);
            return shoppingCartService.calculateCalories(user);
        }
        return 0;
    }
}
