package com.ensak.ticketing_system.DTO.requests.user;

import com.ensak.ticketing_system.Entities.Organisation;
import com.ensak.ticketing_system.Entities.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
public class UserRequestDTO {


    private String username;
    private String email;
    private String lastName;
    private String firstName;
    private Date creationDate;
    //private String password;
    private String role;
    private Long organisationId;
    private boolean available;
}
