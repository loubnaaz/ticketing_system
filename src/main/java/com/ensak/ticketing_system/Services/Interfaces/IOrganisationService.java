package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.OrganisationDTO;
import com.ensak.ticketing_system.DTO.requests.Organisation.OrganisationRequestDTO;
import com.ensak.ticketing_system.DTO.requests.user.UserRequestDTO;
import com.ensak.ticketing_system.DTO.responses.Organisation.OrganisationResponseDTO;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.Organisation;

import java.util.List;

public interface IOrganisationService {

    //List<OrganisationDTO> getOrganisationList();

    //OrganisationDTO getOrganisationById(Long organisationId);

   // OrganisationDTO addOrganisation(OrganisationDTO organisationDTO);

   // OrganisationDTO updateOrganisation(Long organisationId, OrganisationDTO organisationDTO);


   // void deleteOrganisationById(Long organisationId);

    List<Organisation> getActiveOrganisations();

    List<Organisation> getInactiveOrganisations();

    void deactivateOrganisation(Long organisationId);

    void activateOrganisation(Long organisationId);

    void addOrganisation(OrganisationRequestDTO organisationRequestDTO);

    void updateOrganisation(Long organisationId, OrganisationRequestDTO organisationRequestDTO);

    void reassignAndDelete(Long organisationId, Long targetOrgId);


    //querying the database (use response)
    List<OrganisationResponseDTO> getOrganisationList();
    OrganisationResponseDTO getOrganisationById(Long organisationId);

    boolean hasUsers(Long organisationId);
}
