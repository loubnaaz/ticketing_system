package com.ensak.ticketing_system.DTO.responses.Organisation;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class OrganisationResponseDTO {

    private Long organisationId;

    private String nom;

    private String adresse;

    private String telephone;

    private String email;

    private int nombreUsers;

    private int nombreTickets;
    private Date creationDate;
}
