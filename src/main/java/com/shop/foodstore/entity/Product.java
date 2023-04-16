package com.shop.foodstore.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotEmpty(message="Can't be empty")
    @Column(name = "name")
    private String name;

    @NotEmpty(message="Can't be empty")
    @Column(name = "type")
    private String type;

    @NotEmpty(message="Can't be empty")
    @Column(name = "quantity")
    private String quantity;

    @NotNull(message="Can't be empty")
    @Column(name = "price")
    private BigDecimal price;

    @NotNull(message="Can't be empty")
    @Column(name = "weight")
    private double weight;

    @NotNull(message="Can't be empty")
    @Column(name = "calories")
    private double calories;

    @NotEmpty(message="Can't be empty")
    @Column(name = "image")
    private String image;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Product product = (Product) o;
        return id != null && Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
