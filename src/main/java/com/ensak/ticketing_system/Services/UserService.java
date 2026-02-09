package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.DTO.UserDTO;
import com.ensak.ticketing_system.Entities.*;
import com.ensak.ticketing_system.Repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<UserDTO> getUserList() {
        return repo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }


    public UserDTO getUserById(Long id) {
        Users user = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("user not found"));
        return mapToDTO(user);
    }

    public UserDTO updateUser(Long id, UserDTO dto) {
        Users users = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("user is not found"));

        users.setNom(dto.getNom());
        users.setPrenom(dto.getPrenom());
        users.setEmail(dto.getEmail());
        users.setRole(dto.getRole());
        users.setDateCreation(dto.getDateCreation());
        return mapToDTO(repo.save(users));
    }


    public UserDTO addUser(UserDTO dto) {
        Users user;

        switch (dto.getRole()) {
            case ADMIN -> {
                user = new Admin();
            }
            case AGENT -> {
                Agent agent = new Agent();
                agent.setDisponible(dto.isDisponible());
                user = agent;
            }
            case DEMANDEUR -> {
                user = new Demandeur();
            }
            default -> throw new IllegalArgumentException("Invalid role");
        }
        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setDateCreation(dto.getDateCreation());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        return mapToDTO(repo.save(user));
    }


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


        if (user instanceof Agent agent) {
            dto.setDisponible(agent.isDisponible());
        }

        return dto;
    }
}
