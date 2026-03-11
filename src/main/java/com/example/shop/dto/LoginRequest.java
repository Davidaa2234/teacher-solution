package com.example.shop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    @NotBlank(message = "loginId 不可空白")
    private String loginId;

    @NotBlank(message = "password 不可空白")
    private String password;
}
