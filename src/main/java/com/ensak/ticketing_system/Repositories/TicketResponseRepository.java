package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.TicketResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketResponseRepository extends JpaRepository<TicketResponse,Long>{

    List<TicketResponse> findByTicketTicketIdOrderByCreatedAtAsc(Long ticketId);

}
