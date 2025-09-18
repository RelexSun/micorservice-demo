package com.kshrd.service;

import com.kshrd.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);

    int count();

    List<UserDto> getAll();

    List<UserDto> getByUsername(String username);

    UserDto getById(String id);

    void assignToGroup(String userId, String groupId);

    void assignRole(String userId, String roleName);
}
