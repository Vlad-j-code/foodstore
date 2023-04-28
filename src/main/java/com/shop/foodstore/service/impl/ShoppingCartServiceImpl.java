package com.shop.foodstore.service.impl;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.entity.User;
import com.shop.foodstore.service.ShoppingCartService;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
@Transactional
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private final Map<Product, Integer> products = new HashMap<>();

    @Override
    public void addProduct(Product product) {
        int count = products.getOrDefault(product, 0) + 1;
        products.put(product, count);
    }

    @Override
    public void removeProduct(Product product) {
        if (products.containsKey(product)) {
            if (products.get(product) > 1)
                products.replace(product, products.get(product) - 1);
            else if (products.get(product) == 1) {
                products.remove(product);
            }
        }
    }

    @Override
    public void removeProductLine(Product product) {
        products.remove(product);
    }

    @Override
    public void removeAll() {
        products.clear();
    }

    @Override
    public Map<Product, Integer> getProductsInCart() {
        return Collections.unmodifiableMap(products);
    }

    @Override
    public BigDecimal getTotal() {
        return products.entrySet().stream()
                .map(entry -> entry.getKey().getPrice().multiply(BigDecimal.valueOf(entry.getValue())))
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }

    @Override
    public long calculateCalories(User user) {
        if (user.getGender() == 'M') {
            long caloriesForMale = calorieCalculationAccordingMifflinSanGeorFormula(user.getWeight(), user.getHeight(), user.getBirthDate()) + 5;
            return Math.round(caloriesForMale * user.getPhysicalActivity());
        } else {
            long caloriesForFemale = calorieCalculationAccordingMifflinSanGeorFormula(user.getWeight(), user.getHeight(), user.getBirthDate()) - 161;
            return Math.round(caloriesForFemale * user.getPhysicalActivity());
        }
    }

    @Override
    public double calculateHowManyDaysFoodWillLast(User user) {
        return Math.round((getProductsCalories() / calculateCalories(user)) * 10.0) / 10.0;
    }

    @Override
    public long getTotalCalories() {
        return Math.round(getProductsCalories());
    }

    private long calorieCalculationAccordingMifflinSanGeorFormula(int weight, int height, Date birthDate) {
        LocalDate now = LocalDate.now();
        Period p = Period.between(birthDate.toLocalDate(), now);
        double result = (10 * weight) + (6.25 * height) - (5 * (p.getYears()));
        return Math.round(result);
    }

    private double getProductsCalories() {
        return products.entrySet().stream().mapToDouble(e -> (e.getKey().getCalories() * e.getKey().getWeight() / 100) * e.getValue()).sum();
    }
}
