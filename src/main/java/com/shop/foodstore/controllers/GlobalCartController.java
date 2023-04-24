package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Map;

@ControllerAdvice
public class GlobalCartController {

    private final ShoppingCartService shoppingCartService;

    @Autowired
    public GlobalCartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @ModelAttribute("globalCartSize")
    public int globalCartSize() {
        return shoppingCartService.getProductsInCart().size();
    }

    @ModelAttribute("globalCart")
    public Map<Product, Integer> globalCartProducts() {
        return shoppingCartService.getProductsInCart();
    }
}
