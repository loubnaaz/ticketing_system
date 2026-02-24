package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.OrganisationDTO;

import java.util.List;

public interface IOrganisationService {

    List<OrganisationDTO> getOrganisationList();

    OrganisationDTO getOrganisationById(Long organisationId);

    OrganisationDTO addOrganisation(OrganisationDTO organisationDTO);

    OrganisationDTO updateOrganisation(Long organisationId, OrganisationDTO organisationDTO);

    void deleteOrganisationById(Long organisationId);
}
