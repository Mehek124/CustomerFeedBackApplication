package com.example.CustomerFeedback.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserRegistrationDTO {

    private String username;
    private String email;
    private String password;
    private String confirmPassword;
}
