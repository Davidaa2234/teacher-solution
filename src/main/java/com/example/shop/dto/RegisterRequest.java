package com.example.shop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    @NotBlank(message = "username 不可空白")
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank(message = "email 不可空白")
    @Email(message = "email 格式錯誤")
    private String email;

    @NotBlank(message = "password 不可空白")
    @Size(min = 6, max = 100)
    private String password;
}
