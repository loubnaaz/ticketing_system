package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketRequestDto;
import com.ensak.ticketing_system.DTO.requests.ticket.UpdateTicketStatusDto;
import com.ensak.ticketing_system.DTO.requests.user.UserRequestDTO;
import com.ensak.ticketing_system.DTO.responses.ticket.TicketResponseDto;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.Ticket;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ITicketService {
    //querying the database (use response)
    List<TicketResponseDto> getTicketList();

    TicketResponseDto getTicketById(Long ticketId);

    TicketResponseDto addTicket( TicketRequestDto ticketRequest);

    List<TicketResponseDto> getOrganisationTickets();

    void updateTicket(Long ticketId, UpdateTicketStatusDto updateTicketStatusDto);

    void deleteTicketById(Long ticketId);


    List<TicketResponseDto> getMyTickets();
}
// void updateTicket(TicketRequestDto ticketRequest);

//void updateTicket(Long ticketId, TicketRequestDto ticketRequest);