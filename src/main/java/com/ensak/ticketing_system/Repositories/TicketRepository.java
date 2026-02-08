package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {


}
