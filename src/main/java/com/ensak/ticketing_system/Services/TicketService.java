package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Services.Interfaces.ITicketService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TicketService implements ITicketService {

    private final TicketRepository repo;
    public TicketService(TicketRepository repo) {
        this.repo = repo;
    }


    @Override
    public List<TicketDTO> getTicketList() {
        return repo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }


    @Override
    public TicketDTO getTicketById(Long ticketId) {
        Ticket ticket = repo.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));
        return mapToDTO(ticket);
    }

    @Override
    public TicketDTO addTicket(TicketDTO dto) {
        Ticket ticket = mapToEntity(dto);
        ticket.setDateCreation(new Date());
        ticket.setDateMiseAJour(new Date());

        Ticket saved = repo.save(ticket);
        return mapToDTO(saved);
    }

    @Override
    public TicketDTO updateTicket(Long ticketId, TicketDTO dto) {
        Ticket ticket = repo.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));

        ticket.setStatut(dto.getStatut());
        ticket.setDateMiseAJour(new Date());

        return mapToDTO(repo.save(ticket));
    }
    @Override
    public void deleteTicketById(Long ticketId) {
        repo.deleteById(ticketId);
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
}
