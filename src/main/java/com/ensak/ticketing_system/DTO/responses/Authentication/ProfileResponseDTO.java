package com.ensak.ticketing_system.DTO.responses.Authentication;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileResponseDTO {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String username;

    private String role;

    private Boolean available;
}