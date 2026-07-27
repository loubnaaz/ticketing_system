package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.requests.user.UserRequestDTO;
import com.ensak.ticketing_system.DTO.responses.Organisation.OrganisationResponseDTO;
import com.ensak.ticketing_system.DTO.responses.user.AgentWorkloadDTO;
import com.ensak.ticketing_system.DTO.responses.user.CustomerProfileDTO;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.*;
import com.ensak.ticketing_system.Repositories.OrganisationRepository;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Repositories.UserRepository;
import com.ensak.ticketing_system.Services.Interfaces.IOrganisationService;
import com.ensak.ticketing_system.Services.Interfaces.IUserService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {


    private final ModelMapper mapper;
    private final UserRepository repo;
    private final OrganisationRepository organisationRepository;
    private final TicketRepository ticketRepository;
    private final NotificationService notificationService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<UserResponseDTO> getUserList() {
        // get the list of user entities from the db
        List<Users> users = repo.findAll(Sort.by(
                        Sort.Direction.DESC,
                        "dateCreation"
                )
        );
        // System.out.println("Users from DB: " + users);

        // convert  user entity to userResponse object
        List<UserResponseDTO> userResponse = users
                //stream all users
                .stream()
                //map from user to UserResponseDTO.class
                .map(user -> {
                    UserResponseDTO dto = mapper.map(user, UserResponseDTO.class);

                    if (user.getOrganisation() != null) {
                        dto.setOrganisationId(
                                user.getOrganisation().getOrganisationId()
                        );
                    }

                    return dto;
                })
                .toList();
        // System.out.println("Mapped DTOs: " + userResponse);
        return userResponse;
    }

    @Override
    public List<UserResponseDTO> getActiveUsers() {

        return repo.findByActiveTrue(Sort.by(
                                Sort.Direction.DESC,
                                "creationDate"
                        )
                )
                .stream()
                .map(user -> {

                    UserResponseDTO dto =
                            mapper.map(
                                    user,
                                    UserResponseDTO.class
                            );

                    dto.setOrganisationId(
                            user.getOrganisation()
                                    .getOrganisationId()
                    );

                    return dto;
                })
                .toList();
    }

    @Override
    public List<UserResponseDTO> getInactiveUsers() {

        return repo.findByActiveFalse(Sort.by(
                                Sort.Direction.DESC,
                                "creationDate"
                        )
                )
                .stream()
                .map(user -> {

                    UserResponseDTO dto = mapper.map(
                            user,
                            UserResponseDTO.class
                    );

                    dto.setOrganisationId(
                            user.getOrganisation()
                                    .getOrganisationId()
                    );

                    return dto;
                })
                .toList();
    }

    @Override
    @Transactional
    public void deactivateUser(Long id) {

        Users user = repo.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Utilisateur introuvable"));

        // Already inactive
        if (!user.isActive()) {
            return;
        }

        // ADMIN CHECK
        if (user.getRole() == Role.ADMIN) {

            long activeAdmins =
                    repo.countByRoleAndActiveTrue(Role.ADMIN);

            if (activeAdmins <= 1) {

                throw new UserDeactivationException(
                        "Impossible de désactiver le dernier administrateur."
                );
            }
        }

        // AGENT CHECK
        if (user.getRole() == Role.AGENT) {

            long openTickets =
                    ticketRepository.countOpenTicketsAssignedToAgent(
                            user.getId()
                    );

            if (openTickets > 0) {

                throw new UserDeactivationException(
                        "Impossible de désactiver cet agent. "
                                + openTickets
                                + " ticket(s) lui sont encore affectés."
                );
            }
        }

        user.setActive(false);

        repo.save(user);
    }

    @Override
    @Transactional
    public void activateUser(Long id) {

        Users user = repo.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Utilisateur introuvable"));

        user.setActive(true);

        repo.save(user);
    }

    @Override
    public UserResponseDTO getUserById(Long id) {

        Users user = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + id)
                );

        UserResponseDTO dto = mapper.map(user, UserResponseDTO.class);

        if (user.getOrganisation() != null) {
            dto.setOrganisationId(user.getOrganisation().getOrganisationId());
            dto.setOrganisationName(user.getOrganisation().getNom()
            );
        }

        return dto;
    }

    @Override
    public UserResponseDTO addUser(UserRequestDTO userRequestDTO) {

        Role role = Role.valueOf(
                userRequestDTO.getRole().toUpperCase()
        );

        Users user;

        switch (role) {

            case ADMIN -> user = mapper.map(userRequestDTO, Admin.class);

            case AGENT -> {
                Agent agent = mapper.map(userRequestDTO, Agent.class);
                agent.setAvailable(true);
                user = agent;
            }

            case DEMANDEUR -> user = mapper.map(userRequestDTO, Demandeur.class);

            default -> throw new RuntimeException("Invalid role");
        }

        user.setRole(role);

        Organisation organisation;

        if (role == Role.ADMIN || role == Role.AGENT) {

            // MyPyli (id = 7)
            organisation = organisationRepository.findById(7L)
                    .orElseThrow(() -> new RuntimeException("MyPyli organisation not found"));

        } else {

            if (userRequestDTO.getOrganisationId() == null) {
                throw new RuntimeException("Organisation is required for a demandeur");
            }

            organisation = organisationRepository.findById(userRequestDTO.getOrganisationId())
                    .orElseThrow(() -> new RuntimeException("Organisation not found"));
        }

        user.setOrganisation(organisation);
        String temporaryPassword =
                notificationService.generateTemporaryPassword();

        user.setPassword(
                passwordEncoder.encode(temporaryPassword)
        );

        user.setEnabled(true);

        Users savedUser = repo.save(user);
        System.out.println("Organisation object = " + savedUser.getOrganisation());

        System.out.println("Organisation ID = " +
                savedUser.getOrganisation().getOrganisationId());
        notificationService.sendWelcomeEmail(
                savedUser,
                temporaryPassword
        );

        UserResponseDTO dto =
                mapper.map(savedUser, UserResponseDTO.class);
        System.out.println("DTO organisationId = " + dto.getOrganisationId());
        dto.setOrganisationId(savedUser.getOrganisation().getOrganisationId());
        return dto;
        //notificationService.sendVerificationEmail(user);
    }


    @Override
    public void updateUser(Long id, UserRequestDTO userRequestDTO) {

        Users user = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        mapper.map(userRequestDTO, user);

        Role role = Role.valueOf(userRequestDTO.getRole().toUpperCase());

        user.setRole(role);

        Organisation organisation;

        if (role == Role.ADMIN || role == Role.AGENT) {

            organisation = organisationRepository.findById(7L)
                    .orElseThrow(() ->
                            new RuntimeException("MyPyli organisation not found")
                    );

        } else {

            if (userRequestDTO.getOrganisationId() == null) {
                throw new RuntimeException("Organisation is required");
            }

            organisation = organisationRepository
                    .findById(userRequestDTO.getOrganisationId())
                    .orElseThrow(() ->
                            new RuntimeException("Organisation not found")
                    );

        }

        user.setOrganisation(organisation);

        repo.save(user);
    }

    @Override
    public void deleteUserById(Long id) {
        repo.deleteById(id);
    }

    public CustomerProfileDTO getCustomerProfile(Long id) {
        //Find the user
        Users user = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
        //Create the DTO
        CustomerProfileDTO dto = new CustomerProfileDTO();
        //Fill the user information
        dto.setId(user.getId());
        dto.setLastName(user.getLastName());
        dto.setFirstName(user.getFirstName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());

        if (user.getOrganisation() != null) {
            dto.setOrganisation(user.getOrganisation().getNom());
        }

        //Fill the statistics
        dto.setTotalTickets(
                ticketRepository.countByDemandeurId(id));

        dto.setResolvedTickets(
                ticketRepository.countByDemandeurIdAndStatut(
                        id,
                        Statut.RESOLU));

        dto.setCriticalTickets(
                ticketRepository.countByDemandeurIdAndPriorite(
                        id,
                        Priorite.CRITIQUE));

        dto.setOpenTickets(
                ticketRepository.countOpenTickets(id));
       // Fill the dates

        ticketRepository
                .findFirstByDemandeurIdOrderByDateCreationAsc(id)
                .ifPresent(ticket ->
                        dto.setFirstTicket(ticket.getDateCreation()));

        ticketRepository
                .findFirstByDemandeurIdOrderByDateMiseAJourDesc(id)
                .ifPresent(ticket ->
                        dto.setLastActivity(ticket.getDateMiseAJour()));
        return dto;

    }


}