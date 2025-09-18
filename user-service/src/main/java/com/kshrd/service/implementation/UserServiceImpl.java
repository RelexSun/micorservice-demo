package com.kshrd.service.implementation;

import com.kshrd.dto.request.UserRequest;
import com.kshrd.exception.NotFoundException;
import com.kshrd.model.User;
import com.kshrd.repository.UserRepository;
import com.kshrd.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(UserRequest user) {
        User user1 = user.toEntity();
        return userRepository.save(user1);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    @Override
    public User updateUser(Long id, UserRequest user) {
        User user1 = getUserById(id);
        user1.setEmail(user.getEmail());
        user1.setName(user.getName());
        return userRepository.save(user1);
    }

    @Override
    public void deleteUserById(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
}

