package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.Entities.Ticket;

import java.util.List;

public interface ITicketService {

    List<TicketDTO> getTicketList();

    TicketDTO getTicketById(Long ticketId);

    TicketDTO addTicket(TicketDTO ticketDTO);

    TicketDTO updateTicket(Long ticketId, TicketDTO ticketDTO);

    void deleteTicketById(Long ticketId);
}
