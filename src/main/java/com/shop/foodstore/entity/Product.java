package com.shop.foodstore.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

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
    private double price;

    @NotNull(message="Can't be empty")
    @Column(name = "weight")
    private double weight;

    @NotNull(message="Can't be empty")
    @Column(name = "calories")
    private double calories;

    @NotEmpty(message="Can't be empty")
    @Column(name = "image")
    private String image;

}
