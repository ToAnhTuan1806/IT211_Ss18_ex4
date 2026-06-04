package com.example.ex4.service;

import com.example.ex4.dto.UpdateRoleRequest;
import com.example.ex4.dto.UserResponse;
import com.example.ex4.entity.User;
import com.example.ex4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // ADMIN cập nhật role cho user khác
    public UserResponse updateRole(Long id, UpdateRoleRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        user.setRole(request.getRole());
        User savedUser = userRepository.save(user);

        return toResponse(savedUser);
    }

    // Lấy thông tin user đang đăng nhập
    public UserResponse getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        return toResponse(user);
    }

    // Chuyển Entity sang DTO
    private UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .phone(user.getPhone())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}