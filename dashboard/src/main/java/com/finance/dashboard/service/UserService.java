package com.finance.dashboard.service;

import com.finance.dashboard.exception.BadRequestException;
import com.finance.dashboard.model.Role;
import com.finance.dashboard.model.Status;
import com.finance.dashboard.model.User;
import com.finance.dashboard.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User updateUserRole(Long userId, Role role) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found"));

        user.setRole(role);
        return userRepository.save(user);
    }

    public User updateUserStatus(Long userId, Status status) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found"));

        user.setStatus(status);
        return userRepository.save(user);
    }
}
