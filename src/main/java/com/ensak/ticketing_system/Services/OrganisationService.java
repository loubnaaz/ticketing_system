package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.requests.Organisation.OrganisationRequestDTO;
import com.ensak.ticketing_system.DTO.responses.Organisation.OrganisationResponseDTO;
import com.ensak.ticketing_system.Entities.Organisation;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Repositories.OrganisationRepository;
import com.ensak.ticketing_system.Services.Interfaces.IOrganisationService;
import com.ensak.ticketing_system.exception.OrganisationHasUsersException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor

public class OrganisationService implements IOrganisationService{
    private final ModelMapper mapper;
    private final OrganisationRepository Orgarepo;


    @Override
    public List< OrganisationResponseDTO > getOrganisationList() {
        // get the list of user entities from the db
        List<Organisation> organisations = Orgarepo.findAll(Sort.by(
                        Sort.Direction.DESC,
                        "creationDate"
                )
        );
       // System.out.println("organisations from DB: " + organisations);

        // convert  user entity to OrganisationResponse object
        List<OrganisationResponseDTO> organisationsResponse = organisations
                //stream all Organisations
                .stream()
                //map from Organisation to OrganisationResponseDTO.class
                .map(organisation->mapper.map(organisation, OrganisationResponseDTO.class))
                .toList();

        return organisationsResponse;
    }

    @Override
        public OrganisationResponseDTO
        getOrganisationById(Long organisationId) {
        // get the list of user entities from the db
            Organisation organisation =
                    Orgarepo.findById(organisationId)
                            .orElseThrow(() ->
                                    new RuntimeException( "Organisation not found with id: " + organisationId
                                    )
                            );

            return mapper.map(
                    organisation,
                    OrganisationResponseDTO.class
            );
        }

    @Override

    public void addOrganisation(OrganisationRequestDTO organisationRequestDTO) {
        Organisation organisation = mapper.map(organisationRequestDTO, Organisation.class);
        Orgarepo.save(organisation);
    }

    @Override
    public void updateOrganisation(
            Long organisationId,
            OrganisationRequestDTO dto
    ) {

        Organisation organisation =
                Orgarepo.findById(organisationId)
                        .orElseThrow(() ->
                                new RuntimeException("Organisation not found")
                        );

        mapper.map(dto, organisation);

        Orgarepo.save(organisation);
    }

  /*  @Override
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
*/

    @Override
    public List<Organisation> getActiveOrganisations() {

        return Orgarepo.findByActiveTrue(Sort.by(
                Sort.Direction.DESC,
                "creationDate"
        ));
    }
    @Override
    public List<Organisation> getInactiveOrganisations() {
        return Orgarepo.findByActiveFalse(Sort.by(
                Sort.Direction.DESC,
                "creationDate"
        ));
    }

    @Override
    public void deactivateOrganisation(Long organisationId) {

        Organisation org = Orgarepo.findById(organisationId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Organisation introuvable"));

        org.setActive(false);

        Orgarepo.save(org);
    }
    @Override
    public void activateOrganisation(Long organisationId) {

        Organisation org = Orgarepo.findById(organisationId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Organisation introuvable"));

        org.setActive(true);

        Orgarepo.save(org);
    }
    @Override
    @Transactional
    public void reassignAndDelete(Long organisationId, Long targetOrgId) {

        Organisation org = Orgarepo.findById(organisationId)
                .orElseThrow(() -> new EntityNotFoundException("Organisation introuvable"));

        Organisation target = Orgarepo.findById(targetOrgId)
                .orElseThrow(() -> new EntityNotFoundException("Organisation cible introuvable"));

        // move users
        for (Users user : org.getUsers()) {
            user.setOrganisation(target);
        }

        org.getUsers().clear();

        Orgarepo.delete(org);
    }
    @Override
    public boolean hasUsers(Long organisationId) {

        Organisation org = Orgarepo.findById(organisationId)
                .orElseThrow(() -> new EntityNotFoundException("Organisation introuvable"));

        return !org.getUsers().isEmpty();
    }
}

  /*  @Transactional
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

}*/

