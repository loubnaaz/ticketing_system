package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    TicketService ticketService;

    @GetMapping("/all")
    public List<Ticket> getTickets(){
    return ticketService.getTicketList();
    }

    @GetMapping("/{ticketId}")
    public Ticket getTicketId(@PathVariable Long ticketId) {
    return ticketService.getTicketById(ticketId);
    }

    @PostMapping ("/add-ticket")
    public Ticket AddTicket(@RequestBody Ticket ticket){

    return ticketService.addTicket(ticket);

    }

    @PutMapping("/update-ticket/{ticketId}")
    public Ticket UpdateTicket(@PathVariable Long ticketId , @RequestBody Ticket ticket){
        return ticketService.UpdateTicket(ticketId, ticket);
    }


    @DeleteMapping("/{ticketId}")
    public ResponseEntity<Void> DeleteTicket(@PathVariable Long ticketId){

        ticketService.DeleteTicketById(ticketId);
        return ResponseEntity.noContent().build();
    }


}
