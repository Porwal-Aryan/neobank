package com.aryan.neobank.dto.response;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {
    private Long userId;
    private String firstName;
    private String email;
    private String accessToken;
    private String refreshToken;
}
