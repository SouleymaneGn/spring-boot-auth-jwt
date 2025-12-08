package com.souleymane.spring_boot_auth_jwt.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserDto {
    private String email;
    private String password;

    private String fullName;
}
