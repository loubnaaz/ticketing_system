package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketRequestDto;
import com.ensak.ticketing_system.DTO.requests.ticket.UpdateTicketStatusDto;
import com.ensak.ticketing_system.DTO.responses.PieceJointe.PieceJointeResponseDTO;
import com.ensak.ticketing_system.DTO.responses.ticket.TicketResponseDto;
import com.ensak.ticketing_system.Entities.*;
import com.ensak.ticketing_system.Repositories.OrganisationRepository;
import com.ensak.ticketing_system.Repositories.PieceJointeRepository;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Repositories.UserRepository;
import com.ensak.ticketing_system.Services.Interfaces.ITicketService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService implements ITicketService {
    private final ModelMapper mapper;
    private final TicketRepository ticketRepository;
    private final NotificationService notificationService;
    private final UserRepository usersRepository;
    private final PieceJointeService pieceJointeService;
    private final OrganisationRepository organisationRepository;

    @Override
    public List<TicketResponseDto> getTicketList() {

        return ticketRepository.findAllOrdered()
                .stream()
                .map(this::mapToDto)
                .toList();
    }
    @Override
    public List<TicketResponseDto> getOrganisationTickets() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        Users currentUser = usersRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Utilisateur introuvable"));

        Long organisationId =
                currentUser.getOrganisation()
                        .getOrganisationId();

        List<Ticket> tickets =
                ticketRepository
                        .findByOrganisationOrganisationId(
                                organisationId,
                                Sort.by(
                                        Sort.Direction.DESC,
                                        "dateCreation"
                                )
                        );

        return tickets.stream()
                .map(ticket ->
                        mapper.map(
                                ticket,
                                TicketResponseDto.class
                        ))
                .toList();
    }

    @Override
    public List<TicketResponseDto> getMyTickets() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        Users currentUser =
                usersRepository.findByEmail(email)
                        .orElseThrow();


        List<Ticket> tickets =
                ticketRepository.findByDemandeurId(
                        currentUser.getId(),
                        Sort.by(
                                Sort.Direction.DESC,
                                "dateCreation"
                        )
                );
        return tickets.stream()
                .map(ticket ->
                        mapper.map(
                                ticket,
                                TicketResponseDto.class
                        )
                )
                .toList();
    }


    @Override
    public TicketResponseDto getTicketById(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        return mapToDto(ticket);
    }

    @Override
    public TicketResponseDto addTicket(
            TicketRequestDto ticketRequest ){

        Authentication auth =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = auth.getName();

        Users demandeur =
                usersRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Ticket ticket =
                mapper.map(ticketRequest, Ticket.class);

        ticket.setStatut(Statut.ASSIGNED);

        ticket.setDemandeur(demandeur);

        ticket.setOrganisation(
                demandeur.getOrganisation());

        Users selectedAgent =
                findAvailableAgent();

        ticket.setAgent(selectedAgent);

        Ticket saved =
                ticketRepository.save(ticket);
/*
        for (MultipartFile file : files) {

            pieceJointeService.addPieceJointeToTicket(
                    saved.getTicketId(),
                    file
            );
        }*/

        saved = ticketRepository.findById(saved.getTicketId())
                .orElseThrow();
        notificationService.notifyTicketCreated(ticket);
        notificationService.notifyTicketAssigned(ticket);
        return mapToDto(saved);
    }

//Trouver l'agent qui a le moins de tickets.
    private Users findAvailableAgent() {

        List<Users> agents =
                usersRepository.findByRoleAndAvailableTrue(Role.AGENT);

        Users selectedAgent = null;

        long minTickets = Long.MAX_VALUE;

        for (Users agent : agents) {

            long activeTickets =
                    ticketRepository.countByAgentAndStatutNot(
                            agent,
                            Statut.RESOLU);

            System.out.println(
                    agent.getFirstName()
                            + " -> "
                            + activeTickets
            );

            if (activeTickets < 10 &&
                    activeTickets < minTickets) {

                minTickets = activeTickets;
                selectedAgent = agent;
            }
        }

        return selectedAgent;
    }

    @Override
    public void updateTicket(Long ticketId, UpdateTicketStatusDto updateTicketStatusDto) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setStatut(updateTicketStatusDto.getStatut());

      /*  // simple fields with mapper
        mapper.map(ticketRequest, ticket);

        // relations manually

        if(ticketRequest.getDemandeurId() != null){

            Users demandeur = usersRepository.findById(ticketRequest.getDemandeurId())
                    .orElseThrow(() -> new RuntimeException("Demandeur not found"));

            ticket.setDemandeur(demandeur);
        }

        if(ticketRequest.getAgentId() != null){

            Users agent = usersRepository.findById(ticketRequest.getAgentId())
                    .orElseThrow(() -> new RuntimeException("Agent not found"));

            ticket.setAgent(agent);
        }

        if(ticketRequest.getOrganisationId() != null){

            Organisation organisation = organisationRepository
                    .findById(ticketRequest.getOrganisationId())
                    .orElseThrow(() -> new RuntimeException("Organisation not found"));

            ticket.setOrganisation(organisation);
        }*/

        ticketRepository.save(ticket);
    }

    @Override
    public void deleteTicketById(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticketRepository.delete(ticket);
    }

    private TicketResponseDto mapToDto(Ticket ticket) {

        TicketResponseDto dto = mapper.map(ticket, TicketResponseDto.class);

     /*   // map pieces manually
        List<PieceJointeResponseDTO> pieces = ticket.getPiecesJointes()
                .stream()
                .map(p -> mapper.map(p, PieceJointeResponseDTO.class))
                .toList();

        dto.setPiecesJointes(pieces);
*/
        if (ticket.getPiecesJointes() != null) {
            List<PieceJointeResponseDTO> pjDtos = ticket.getPiecesJointes()
                    .stream()
                    .map(pj -> {
                        PieceJointeResponseDTO pjDto = new PieceJointeResponseDTO();
                        //pjDto.setPjId(pj.getPjId());
                        pjDto.setNomOriginal(pj.getNomOriginal());
                        pjDto.setNomStocke(pj.getNomStocke());
                        pjDto.setTypeFichier(pj.getTypeFichier());
                        pjDto.setTaille(pj.getTaille());
                        pjDto.setUrl(pj.getUrl());
                        return pjDto;
                    })
                    .toList();
            dto.setPiecesJointes(pjDtos);
        }
        // relations fix (IMPORTANT BUG in your code: overwritten fields)
        if (ticket.getDemandeur() != null) {
            dto.setDemandeurId(ticket.getDemandeur().getId());
            dto.setDemandeurNom(ticket.getDemandeur().getFirstName() + " " + ticket.getDemandeur().getLastName());
        }

        if (ticket.getAgent() != null) {
            dto.setAgentId(ticket.getAgent().getId());
            dto.setAgentNom(ticket.getAgent().getFirstName() + " " + ticket.getAgent().getLastName());
        }

        if (ticket.getOrganisation() != null) {
            dto.setOrganisationId(ticket.getOrganisation().getOrganisationId());
            dto.setOrganisationNom(ticket.getOrganisation().getNom());
        }

        return dto;
    }
}