package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.OrganisationDTO;
import com.ensak.ticketing_system.Entities.Organisation;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Repositories.OrganisationRepository;
import com.ensak.ticketing_system.Services.Interfaces.IOrganisationService;
import com.ensak.ticketing_system.exception.OrganisationHasUsersException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrganisationService implements IOrganisationService{
    private final OrganisationRepository Orgarepo;
    public OrganisationService(OrganisationRepository Orgarepo) {
        this.Orgarepo = Orgarepo;
    }

    @Override
    public List<OrganisationDTO> getOrganisationList() {
        return Orgarepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public OrganisationDTO getOrganisationById(Long organisationId) {
        Organisation organisation = Orgarepo.findById(organisationId)
                .orElseThrow(() -> new EntityNotFoundException("organisation not found"));
        return mapToDTO(organisation);
    }

    @Override
    public OrganisationDTO addOrganisation(OrganisationDTO organisationDTO) {

        Organisation organisation = mapToEntity(organisationDTO);
        organisation.setNom(organisationDTO.getNom());

        Organisation saved = Orgarepo.save(organisation);
        return mapToDTO(saved);
    }

    @Override
    public OrganisationDTO updateOrganisation(Long organisationId, OrganisationDTO organisationDTO)  {
        Organisation organisation = Orgarepo.findById(organisationId)
                .orElseThrow(() -> new EntityNotFoundException("organisation is not found"));

        organisation.setNom(organisationDTO.getNom());
        return mapToDTO(Orgarepo.save(organisation));
    }

    @Override
    public void deleteOrganisationById(Long organisationId)  {

        Organisation org = Orgarepo.findById(organisationId)
                .orElseThrow(() -> new EntityNotFoundException("Organisation introuvable"));

        if (!org.getUsers().isEmpty()) {
            throw new OrganisationHasUsersException(
                    "Cette organisation contient des utilisateurs. Veuillez les rattacher à une autre organisation avant suppression."
            );
        }

        Orgarepo.delete(org);
    }

    private OrganisationDTO mapToDTO(Organisation organisation) {
        OrganisationDTO dto = new OrganisationDTO();
        dto.setOrganisationId(organisation.getOrganisationId());
        dto.setNom(organisation.getNom());
        return dto;
    }

    private Organisation mapToEntity(OrganisationDTO dto) {
        Organisation organisation = new Organisation();
        organisation.setNom(dto.getNom());
        return organisation;
    }
    @Transactional
    public void reassignUsers(Long fromId, Long toId) {

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Les organisations doivent être différentes");
        }

        Organisation source = Orgarepo.findById(fromId)
                .orElseThrow(() -> new EntityNotFoundException("Organisation source introuvable"));

        Organisation target = Orgarepo.findById(toId)
                .orElseThrow(() -> new EntityNotFoundException("Organisation cible introuvable"));

        if (source.getUsers().isEmpty()) {
            throw new IllegalStateException("Aucun utilisateur à déplacer");
        }

        for (Users user : source.getUsers()) {
            user.setOrganisation(target);
        }

}
}
