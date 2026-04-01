package com.antigravity.leavemanagement.service;

import com.antigravity.leavemanagement.dto.LoginRequest;
import com.antigravity.leavemanagement.dto.UserResponse;
import com.antigravity.leavemanagement.entity.User;

import java.util.Optional;

public interface UserService {
    UserResponse login(LoginRequest loginRequest);
    UserResponse register(User user);
    Optional<User> findById(Long id);
}
