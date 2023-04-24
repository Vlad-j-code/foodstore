package com.shop.foodstore.service;

import com.shop.foodstore.entity.Product;

import java.math.BigDecimal;
import java.util.Map;

public interface ShoppingCartService {

    void addProduct(Product product);

    void removeProduct(Product product);

    void removeProductLine(Product product);

    void removeAll();

    Map<Product, Integer> getProductsInCart();

    BigDecimal getTotal();
}
