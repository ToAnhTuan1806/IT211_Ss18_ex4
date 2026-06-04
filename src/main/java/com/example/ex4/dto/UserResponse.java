package com.example.ex4.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;
    private String phone;
    private String email;
    private String role;
}