package com.shop.foodstore.service;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.entity.User;

import java.math.BigDecimal;
import java.util.Map;

public interface ShoppingCartService {

    void addProduct(Product product);

    void removeProduct(Product product);

    void removeProductLine(Product product);

    void removeAll();

    Map<Product, Integer> getProductsInCart();

    BigDecimal getTotal();

    long calculateCalories(User user);

    double calculateHowManyDaysFoodWillLast(User user);

    long getTotalCalories();
}
