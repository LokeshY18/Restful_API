package com.SpringBoot.REST.APIs.service;

import com.SpringBoot.REST.APIs.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getById(Long id);
    List<User> getAllUsers();
    User updateUser(User user);
    void deleteUser(Long id);
}
