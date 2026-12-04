package com.shop.foodstore.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NotEmpty(message="Can't be empty")
    @Column(name="email")
    private String email;

    @NotEmpty(message="Can't be empty")
    @Length(min = 6, message="Most be longer than 5")
    @Column(name="password")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    @Column(name = "active")
    private int active;

    @NotEmpty(message="Can't be empty")
    @Column(name = "name")
    private String name;

    @NotNull(message="Can't be empty")
    @Column(name = "birth_date")
    private Date birthDate;

    @NotNull(message="Can't be empty")
    @Column(name = "height")
    private int height;

    @NotNull(message="Can't be empty")
    @Column(name = "weight")
    private int weight;

    @NotEmpty(message="Can't be empty")
    @Column(name = "gender")
    private Character gender;

    @NotNull(message="Can't be empty")
    @Column(name = "physical_activity")
    private double physicalActivity;

    public enum Role {
        USER, ADMIN
    }

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();
}
