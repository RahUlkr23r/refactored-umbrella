package com.user.service.service;

import java.util.List;

import com.user.service.entity.User;

public interface UserService {
    User createUser(User user);
    User getUserById(String userId);
    List<User> getAllUsers();
    User updateUser(String userId, User user);
    void deleteUser(String userId); 
}
