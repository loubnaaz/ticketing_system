package com.ensak.ticketing_system.DTO.responses.Authentication;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {

    private String token;
    private Long expiresIn;
    private String email;
    private String username;
    private String role;

}
