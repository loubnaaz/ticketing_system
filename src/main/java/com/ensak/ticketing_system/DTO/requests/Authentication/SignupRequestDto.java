package com.ensak.ticketing_system.DTO.requests.Authentication;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class SignupRequestDto {

    @NotBlank
    private String username;
    @Email
    private String email;
    private String lastName;
    private String firstName;
    @Size(min = 6)
    private String password;
    private Date creationDate;
    private String role;
    private Long organisationId;
}