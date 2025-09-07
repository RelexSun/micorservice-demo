package com.kshrd.service;

import com.kshrd.dto.request.UserRequest;
import com.kshrd.model.User;

import java.util.List;

public interface UserService {
    User createUser(UserRequest user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, UserRequest user);
    void deleteUserById(Long id);
}
