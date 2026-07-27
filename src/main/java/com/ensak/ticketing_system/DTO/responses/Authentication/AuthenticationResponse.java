package com.ensak.ticketing_system.DTO.responses.Authentication;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthenticationResponse {

    private String token;

    private String role;

    private Long id;
}
