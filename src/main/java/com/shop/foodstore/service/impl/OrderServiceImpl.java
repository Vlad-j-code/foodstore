package com.shop.foodstore.service.impl;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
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

    @Override
    @Transactional
    public void updateOrderStatuses() {

        Instant now = Instant.now();

        List<Order> activeOrders = orderRepository.findByOrderStatusIn(
                List.of(
                        OrderStatus.CONFIRMED,
                        OrderStatus.PROCESSING));

        for (Order order : activeOrders) {

            Instant createdAt = order.getCreatedAt();

            Instant processingDate = createdAt.plus(1, ChronoUnit.DAYS);
            Instant completedDate = createdAt.plus(3, ChronoUnit.DAYS);

            // After 3 days -> COMPLETED
            if (!now.isBefore(completedDate)) {

                order.setOrderStatus(OrderStatus.COMPLETED);

                System.out.println(
                        "Order completed: " + order.getOrderNumber());

            }

            // After 1 day -> PROCESSING
            else if (!now.isBefore(processingDate)
                    && order.getOrderStatus() == OrderStatus.CONFIRMED) {

                order.setOrderStatus(OrderStatus.PROCESSING);

                System.out.println(
                        "Order is processing: " + order.getOrderNumber());
            }
        }
    }

    @Override
    @Transactional
    public void cancelOrder(String orderNumber, User user) {

        Order order = orderRepository
                .findByOrderNumberAndUser(orderNumber, user)
                .orElseThrow(() -> new IllegalStateException("Order not found"));

        if (order.getOrderStatus() != OrderStatus.CREATED &&
                order.getOrderStatus() != OrderStatus.CONFIRMED) {

            throw new IllegalStateException(
                    "This order cannot be cancelled");
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
    }

    @Override
    public long calculateRemainingDeliveryDays(Order order) {

        Instant expectedDeliveryDate = order.getCreatedAt()
                .plusMillis(
                        Math.round(
                                order.getEstimatedDaysToDelivery()
                                        * 86_400_000L));

        long secondsRemaining = Duration.between(
                Instant.now(),
                expectedDeliveryDate).getSeconds();

        if (secondsRemaining <= 0) {
            return 0;
        }

        // Round up to the nearest full day
        return (long) Math.ceil(secondsRemaining / 86400.0);
    }
}
