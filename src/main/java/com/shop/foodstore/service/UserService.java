package com.shop.foodstore.service;

import com.shop.foodstore.entity.User;

public interface UserService {

    void addUser(User user);

    User findUserByEmail(String email);

    void updateUser(User user, String email);
}
