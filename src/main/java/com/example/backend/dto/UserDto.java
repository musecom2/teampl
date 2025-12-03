package com.example.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private Long userId;
    private String username;
    private String password;
    private String email;
    private String addr;
    private String addrDetail;
    private String zipCode;
    private String phone;
    private String role; // USER / ADMIN
}
