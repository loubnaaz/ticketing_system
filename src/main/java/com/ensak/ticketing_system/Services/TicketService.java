package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.PieceJointeDTO;
import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.Entities.PieceJointe;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Repositories.PieceJointeRepository;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Services.Interfaces.ITicketService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class TicketService implements ITicketService {

    private final TicketRepository ticketRepository;
    private final PieceJointeRepository pieceJointeRepository;

    public TicketService(TicketRepository ticketRepository, PieceJointeRepository pieceJointeRepository)
    {
        this.ticketRepository = ticketRepository;
        this.pieceJointeRepository = pieceJointeRepository;

    }


    @Override
    public List<TicketDTO> getTicketList() {
        return ticketRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }


    @Override
    public TicketDTO getTicketById(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));
        return mapToDTO(ticket);
    }

    @Override
    public TicketDTO addTicket(TicketDTO dto) {
        Ticket ticket = mapToEntity(dto);
        ticket.setDateCreation(new Date());
        ticket.setDateMiseAJour(new Date());

        Ticket saved = ticketRepository.save(ticket);
        return mapToDTO(saved);
    }

    @Override
    public TicketDTO updateTicket(Long ticketId, TicketDTO dto) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));

        ticket.setStatut(dto.getStatut());
        ticket.setDateMiseAJour(new Date());

        return mapToDTO(ticketRepository.save(ticket));
    }
    @Override
    public void deleteTicketById(Long ticketId) {
        ticketRepository.deleteById(ticketId);
    }


    private TicketDTO mapToDTO(Ticket ticket) {
        TicketDTO dto = new TicketDTO();
        dto.setTicketId(ticket.getTicketId());
        dto.setSujet(ticket.getSujet());
        dto.setDescription(ticket.getDescription());
        dto.setStatut(ticket.getStatut());
        dto.setPriorite(ticket.getPriorite());
        dto.setDateCreation(ticket.getDateCreation());
        dto.setDateMiseAJour(ticket.getDateMiseAJour());
        if (ticket.getPiecesJointes() != null) {
            List<PieceJointeDTO> pjDtos = ticket.getPiecesJointes()
                    .stream()
                    .map(pj -> {
                        PieceJointeDTO pjDto = new PieceJointeDTO();
                        pjDto.setPjId(pj.getPjId());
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
        return dto;
    }

    private Ticket mapToEntity(TicketDTO dto) {
        Ticket ticket = new Ticket();
        ticket.setSujet(dto.getSujet());
        ticket.setDescription(dto.getDescription());
        ticket.setStatut(dto.getStatut());
        ticket.setPriorite(dto.getPriorite());
        return ticket;
    }


    @Override
    public void addPieceJointe(Long ticketId, MultipartFile file) throws IOException {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));

        // Max 5 PJ rule
        if (ticket.getPiecesJointes().size() >= 5) {
            throw new IllegalStateException("Maximum 5 pièces jointes autorisées");
        }

        // Folder per ticket
        Path ticketDir = Paths.get("uploads/tickets/" + ticketId);
        Files.createDirectories(ticketDir);

        // Unique file name
        String storedName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = ticketDir.resolve(storedName);

        // Save file
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Save metadata
        PieceJointe pj = new PieceJointe();
        pj.setNomOriginal(file.getOriginalFilename());
        pj.setNomStocke(storedName);
        pj.setTypeFichier(file.getContentType());
        pj.setTaille(file.getSize());
        pj.setUrl("/api/pieces-jointes/" + storedName);
        pj.setTicket(ticket);

        pieceJointeRepository.save(pj);
    }

}
