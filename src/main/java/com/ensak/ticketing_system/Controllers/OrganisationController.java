package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.OrganisationDTO;
import com.ensak.ticketing_system.Services.OrganisationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organisation")
public class OrganisationController {

    private final OrganisationService orgaservice;

    public OrganisationController(OrganisationService orgaservice) {

        this.orgaservice = orgaservice;
    }

    @GetMapping("/all")
    public List<OrganisationDTO> getAllOrganisations() {

        return orgaservice.getOrganisationList();
    }
    @GetMapping("/{organisationId}")
    public OrganisationDTO getOrganisationId (@PathVariable Long organisationId) {

        return orgaservice.getOrganisationById(organisationId);
    }

    @PostMapping("/add-organisation")
    public OrganisationDTO addOrganisation (@RequestBody OrganisationDTO  organisationDTO ){

        return orgaservice.addOrganisation(organisationDTO);

    }
    @PutMapping("/update-organisation/{organisationId}")
    public OrganisationDTO updateOrganisation(@PathVariable Long organisationId , @RequestBody OrganisationDTO organisationDTO){
        return orgaservice.updateOrganisation(organisationId, organisationDTO);
    }


    @DeleteMapping("/{organisationId}")
    public ResponseEntity<Void> delete(@PathVariable Long organisationId) {

        orgaservice.deleteOrganisationById(organisationId);
        return ResponseEntity.noContent().build();

    }
    @PutMapping("/{fromId}/reassign/{toId}")
    public ResponseEntity<Void> reassignUsers(
            @PathVariable Long fromId,
            @PathVariable Long toId) {

        orgaservice.reassignUsers(fromId, toId);
        return ResponseEntity.noContent().build();
    }

}


