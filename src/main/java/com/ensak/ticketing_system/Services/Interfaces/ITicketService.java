package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.Entities.Ticket;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ITicketService {

    List<TicketDTO> getTicketList();

    TicketDTO getTicketById(Long ticketId);

    TicketDTO addTicket(TicketDTO ticketDTO);

    TicketDTO updateTicket(Long ticketId, TicketDTO ticketDTO);

    void deleteTicketById(Long ticketId);

    void addPieceJointe(Long ticketId, MultipartFile file) throws IOException;
}
