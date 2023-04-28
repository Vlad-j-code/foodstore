package com.shop.foodstore.service.impl;

import com.shop.foodstore.entity.User;
import com.shop.foodstore.repository.UserRepository;
import com.shop.foodstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Transactional
    @Override
    public void addUser(User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        user.setRole(User.Role.USER);
        user.setActive(1);
        userRepository.save(user);
    }

    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    @Override
    public void updateUser(User user, String email) {
        userRepository.updateUser(user.getName(), user.getGender(), user.getPhysicalActivity(), user.getBirthDate(), user.getHeight(), user.getWeight(), email);
    }
}
