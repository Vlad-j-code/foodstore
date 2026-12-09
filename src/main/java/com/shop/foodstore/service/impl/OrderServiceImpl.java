package com.shop.foodstore.service.impl;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shop.foodstore.entity.Order;
import com.shop.foodstore.entity.Order.OrderStatus;
import com.shop.foodstore.repository.OrderRepository;
import com.shop.foodstore.service.OrderService;
import com.shop.foodstore.entity.OrderItem;
import com.shop.foodstore.entity.Product;
import com.shop.foodstore.entity.User;

@Service
public class OrderServiceImpl implements OrderService{

    private final ProductServiceImpl productServiceImpl;
    private final OrderRepository orderRepository;    

    public OrderServiceImpl(ProductServiceImpl productServiceImpl, OrderRepository orderRepository) {
        this.productServiceImpl = productServiceImpl;
        this.orderRepository = orderRepository;
    }

    @Transactional
    @Override
    public Order createOrder(User user, Map<Product, Integer> products) {

        if (products == null || products.isEmpty()) {
            throw new IllegalStateException("Shopping cart is empty");
        }

        Order order = new Order();

        order.setOrderNumber(UUID.randomUUID().toString());
        order.setUser(user);
        order.setCustomerEmail(user.getEmail());
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setCurrency('$');
        order.setEstimatedDaysToDelivery(3.0);

        BigDecimal totalAmount = BigDecimal.ZERO;
        double totalCalories = 0.0;

        for (Map.Entry<Product, Integer> entry : products.entrySet()) {

            Product cartProduct = entry.getKey();
            Integer quantity = entry.getValue();

            if (quantity == null || quantity <= 0) {
                throw new IllegalArgumentException("Invalid product quantity");
            }

            // Retrieve the latest product information from the database
            Product product = productServiceImpl.findById(cartProduct.getId())
                    .orElseThrow(() -> new IllegalStateException("Product not found"));

            BigDecimal unitPrice = product.getPrice();
            double calories = product.getCalories();

            // Calculate order totals
            totalAmount = totalAmount.add(
                    unitPrice.multiply(BigDecimal.valueOf(quantity)));

            totalCalories += calories * quantity;

            // Create order item
            OrderItem item = new OrderItem();

            item.setProduct(product);
            item.setProductName(product.getName());
            item.setQuantity(quantity.longValue());
            item.setUnitPrice(unitPrice);
            item.setCaloriesPerUnit(calories);

            order.addOrderItem(item);
        }

        order.setTotalAmount(totalAmount);
        order.setTotalCalories(totalCalories);

        return orderRepository.save(order);
    }
}
