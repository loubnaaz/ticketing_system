package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.OrganisationDTO;
import com.ensak.ticketing_system.DTO.requests.Organisation.OrganisationRequestDTO;
import com.ensak.ticketing_system.DTO.requests.user.UserRequestDTO;
import com.ensak.ticketing_system.DTO.responses.Organisation.OrganisationResponseDTO;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.Organisation;
import com.ensak.ticketing_system.Services.OrganisationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/organisation")
public class OrganisationController {

    private final OrganisationService orgaservice;

    public OrganisationController(OrganisationService orgaservice) {

        this.orgaservice = orgaservice;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @GetMapping("/all")
    ResponseEntity<List<OrganisationResponseDTO>> getOrganisationList() {
        List<OrganisationResponseDTO> Organisation = orgaservice.getOrganisationList();
        return ResponseEntity.ok(Organisation);
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @GetMapping("/{organisationId}")
    ResponseEntity<OrganisationResponseDTO> getOrganisationId(@PathVariable Long organisationId) {

        OrganisationResponseDTO  Organisation = orgaservice.getOrganisationById(organisationId);
        return ResponseEntity.ok(Organisation);
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @PostMapping("/add-organisation")
    ResponseEntity<Void> addOrganisation(@RequestBody OrganisationRequestDTO organisationRequestDTO) {
        orgaservice.addOrganisation(organisationRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @PutMapping("/update-organisation/{organisationId}")
    public ResponseEntity<Void> updateOrganisation(
            @PathVariable Long organisationId,
            @RequestBody OrganisationRequestDTO dto
    ) {

        orgaservice.updateOrganisation( organisationId,dto);

        return ResponseEntity.ok().build();
    }

  /*  @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @DeleteMapping("/{organisationId}")
    public ResponseEntity<Void> delete(@PathVariable Long organisationId) {

        orgaservice.deleteOrganisationById(organisationId);
        return ResponseEntity.noContent().build();

    }
*/
// get list of active orga
  @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @GetMapping("/active")
    public ResponseEntity<List<Organisation>> getActive() {

        return ResponseEntity.ok(
                orgaservice.getActiveOrganisations()
        );
    }
    //get list of inactive orga
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @GetMapping("/inactive")
    public ResponseEntity<List<Organisation>> getInactive() {

        return ResponseEntity.ok(
                orgaservice.getInactiveOrganisations()
        );
    }

    //deactivate orga
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @PutMapping("/{organisationId}/deactivate")
    public ResponseEntity<Void> deactivate(
            @PathVariable Long organisationId) {

        orgaservice.deactivateOrganisation(organisationId);

        return ResponseEntity.ok().build();
    }
    //restore orga
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @PutMapping("/{organisationId}/activate")
    public ResponseEntity<Void> activate(
            @PathVariable Long organisationId) {

        orgaservice.activateOrganisation(organisationId);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{organisationId}/transfer/{targetId}")
    public ResponseEntity<Void> deleteWithTransfer(
            @PathVariable Long organisationId,
            @PathVariable Long targetId
    ) {
        orgaservice.reassignAndDelete(organisationId, targetId);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{organisationId}/has-users")
    public ResponseEntity<Map<String, Boolean>> hasUsers(@PathVariable Long organisationId) {

        boolean hasUsers = orgaservice.hasUsers(organisationId);

        return ResponseEntity.ok(Map.of("hasUsers", hasUsers));
    }
 /*   @PutMapping("/{fromId}/reassign/{toId}")
    public ResponseEntity<Void> reassignUsers(
            @PathVariable Long fromId,
            @PathVariable Long toId) {

        orgaservice.reassignUsers(fromId, toId);
        return ResponseEntity.noContent().build();
    }*/

}


