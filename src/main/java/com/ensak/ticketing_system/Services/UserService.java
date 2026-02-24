package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.UserDTO;
import com.ensak.ticketing_system.Entities.*;
import com.ensak.ticketing_system.Repositories.OrganisationRepository;
import com.ensak.ticketing_system.Repositories.UserRepository;
import com.ensak.ticketing_system.Services.Interfaces.IUserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    private final UserRepository repo;
    private final OrganisationRepository organisationRepository;
    public UserService(UserRepository repo, OrganisationRepository organisationRepository) {

        this.repo = repo;
        this.organisationRepository = organisationRepository;
    }


    @Override
    public List<UserDTO> getUserList() {
        return repo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public UserDTO getUserById(Long id) {
        Users user = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("user not found"));
        return mapToDTO(user);
    }
    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        Users users = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("user is not found"));
        //copy values from the DTO to the entity
        users.setNom(dto.getNom());
        users.setPrenom(dto.getPrenom());
        users.setEmail(dto.getEmail());
        users.setRole(dto.getRole());
        users.setDateCreation(dto.getDateCreation());
        if (dto.getOrganisationId() != null) {
            Organisation organisation = organisationRepository.findById(dto.getOrganisationId())
                    .orElseThrow(() -> new EntityNotFoundException("Organisation not found"));
            users.setOrganisation(organisation);
        }

        // convert it back to a DTO and return it
        return mapToDTO(repo.save(users));
    }

    @Override
    public UserDTO addUser(UserDTO dto) {

        Organisation organisation = organisationRepository.findById(dto.getOrganisationId())
                .orElseThrow(() -> new EntityNotFoundException("Organisation not found"));

        Users users;

        switch (dto.getRole()) {
            case ADMIN -> users = new Admin();
            case AGENT -> {
                Agent agent = new Agent();
                agent.setDisponible(dto.isDisponible());
                users = agent;
            }
            case DEMANDEUR -> users = new Demandeur();
            default -> throw new IllegalArgumentException("Invalid role");
        }
        users.setNom(dto.getNom());
        users.setPrenom(dto.getPrenom());
        users.setDateCreation(dto.getDateCreation());
        users.setEmail(dto.getEmail());
        users.setRole(dto.getRole());
        users.setOrganisation(organisation);

        return mapToDTO(repo.save(users));
    }

    @Override
    public void deleteUserById(Long id) {
        repo.deleteById(id);
    }


    private UserDTO mapToDTO(Users user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setNom(user.getNom());
        dto.setPrenom(user.getPrenom());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setDateCreation(user.getDateCreation());
        if (user.getOrganisation() != null) {
            dto.setOrganisationId(user.getOrganisation().getOrganisationId());
        }

        if (user instanceof Agent agent) {
            dto.setDisponible(agent.isDisponible());
        }

        return dto;
    }




}
