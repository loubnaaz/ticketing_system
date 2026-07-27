package com.ensak.ticketing_system.DTO.responses.user;

import com.ensak.ticketing_system.Entities.Organisation;
import com.ensak.ticketing_system.Entities.Role;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
public class UserResponseDTO {

private Long id;
    private String username;
    private String email;
    private String lastName;
    private String firstName;
    private Date creationDate;
    private String role;
    private Long organisationId;
    private String organisationName;
}
