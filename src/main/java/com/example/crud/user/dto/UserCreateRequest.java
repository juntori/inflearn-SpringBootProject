package com.example.crud.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class UserCreateRequest {
    @NotBlank(message = "이름을 입력해주세요!")
    private String name;
    @Email(message = "올바른 이메일 형식으로 입력해주세요!")
    @NotBlank(message = "이메일을 입력해주세요!")
    private String email;

}
