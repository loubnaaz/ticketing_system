package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    @Autowired
    TicketRepository repo;

    public List<Ticket> getTicketList(){
        return repo.findAll();
    }

    public Ticket getTicketById(Long ticketId) {
        return repo.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));
    }


    public Ticket addTicket(Ticket ticket){

        return repo.save(ticket);
    }

    public Ticket UpdateTicket(Long ticketId, Ticket updatedTicket) {
        return repo.findById(ticketId).map(ticket -> {
           // ticket.setSujet(updatedTicket.getSujet());
            //ticket.setDescription(updatedTicket.getDescription());
            ticket.setStatut(updatedTicket.getStatut());
           //ticket.setPriorite(updatedTicket.getPriorite());
            ticket.setDateMiseAJour(updatedTicket.getDateMiseAJour());
            return repo.save(ticket);
        }).orElseThrow(() -> new RuntimeException("ticket not found"));
    }

    public void DeleteTicketById(Long ticketId){
        repo.deleteById(ticketId);

    }
}
