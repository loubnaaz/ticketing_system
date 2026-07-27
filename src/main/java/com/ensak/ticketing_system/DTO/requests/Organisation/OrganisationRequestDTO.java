package com.ensak.ticketing_system.DTO.requests.Organisation;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class OrganisationRequestDTO {
    private String nom;

    private String adresse;

    private String telephone;

    private String email;
    private Date creationDate;
}
