package com.shop.foodstore.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table (name = "orders")
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column (name="order_number", nullable = false, unique = true, updatable = false, length = 36)
    private String orderNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column (name="customer_email",  nullable = false)
    private String customerEmail;
    
    @Enumerated(EnumType.STRING)
    @Column (name="status")
    private OrderStatus orderStatus;

    @Column (name="total_amount",  nullable = false)
    private BigDecimal totalAmount;

    @Column (name="total_calories",  nullable = false)
    private double totalCalories;

    @Column (name="estimated_days",  nullable = false)
    private double estimatedDaysToDelivery;

    @Column (name="currency",  nullable = false, length = 1)
    private Character currency = '$';

    @Column (name="created_at", nullable = false, updatable = false, insertable = false)
    private Instant createdAt;

    @Column (name="updated_at", nullable = false, updatable = false, insertable = false)
    private Instant updatedAt;

    @OneToMany(
        mappedBy = "order",
        cascade = {CascadeType.PERSIST, CascadeType.MERGE},
        fetch = FetchType.LAZY
    )
    private List<OrderItem> orderItems = new ArrayList<>();

    public enum OrderStatus {
        CREATED,
        CONFIRMED,
        PROCESSING,
        COMPLETED,
        CANCELLED
    }

    public void addOrderItem(OrderItem item) {
        orderItems.add(item);
        item.setOrder(this);
    }
}
