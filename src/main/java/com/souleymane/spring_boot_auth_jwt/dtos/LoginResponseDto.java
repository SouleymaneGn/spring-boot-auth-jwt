package com.souleymane.spring_boot_auth_jwt.dtos;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {
    private String token;

    private long expiresIn;


}
