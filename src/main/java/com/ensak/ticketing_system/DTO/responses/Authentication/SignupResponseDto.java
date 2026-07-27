package com.ensak.ticketing_system.DTO.responses.Authentication;


import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class SignupResponseDto {

    private String username;
    private String email;
    private String lastName;
    private String firstName;
    private Date creationDate;
    //@Pattern(regexp = "ADMIN|AGENT|DEMANDEUR", message = "Role must be ADMIN, AGENT or DEMANDEUR")
   // private String role;
    private Long organisationId;
}