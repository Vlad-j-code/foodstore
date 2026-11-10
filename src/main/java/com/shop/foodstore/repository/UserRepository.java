package com.shop.foodstore.repository;

import com.shop.foodstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "SELECT * FROM user WHERE email = ?", nativeQuery = true)
    User findByEmail(String email);

    @Modifying
    @Query(value = "UPDATE user SET name = ?, gender = ?, physical_activity = ?, birth_date = ?, height = ?, weight = ? WHERE email = ?", nativeQuery = true)
    void updateUser(String name, Character gender, double physicalActivity, Date birthDate, double height, double weight, String email);
}
