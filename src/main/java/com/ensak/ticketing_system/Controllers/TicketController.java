package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.PieceJointeDTO;
import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    TicketService ticketService;

    @GetMapping("/all")
    public List<TicketDTO> getTickets(){
    return ticketService.getTicketList();
    }

    @GetMapping("/{ticketId}")
    public TicketDTO getTicketId(@PathVariable Long ticketId) {

        return ticketService.getTicketById(ticketId);
    }

    @PostMapping ("/add-ticket")
    public TicketDTO AddTicket(@RequestBody TicketDTO  ticketDto ){

    return ticketService.addTicket(ticketDto);

    }

    @PutMapping("/update-ticket/{ticketId}")
    public TicketDTO UpdateTicket(@PathVariable Long ticketId , @RequestBody TicketDTO ticketDto){
        return ticketService.updateTicket(ticketId, ticketDto);
    }


    @DeleteMapping("/{ticketId}")
    public void delete(@PathVariable Long ticketId) {
        ticketService.deleteTicketById(ticketId);
    }

    @PostMapping("/{ticketId}/pieces-jointes")
    public ResponseEntity<Void> addPieceJointe(
            @PathVariable Long ticketId,
            @RequestParam("file") MultipartFile file) throws IOException {

        ticketService.addPieceJointe(ticketId, file);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
