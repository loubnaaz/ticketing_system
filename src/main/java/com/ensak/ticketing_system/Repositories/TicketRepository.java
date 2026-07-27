package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.Priorite;
import com.ensak.ticketing_system.Entities.Statut;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Entities.Users;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    //Compter les tickets non résolus d'un agent.
    long countByAgentAndStatutNot(Users agent, Statut statut);
    @Query("""
SELECT COUNT(t)
FROM Ticket t
WHERE t.agent.id = :agentId
AND t.statut IN (
    com.ensak.ticketing_system.Entities.Statut.ASSIGNED,
    com.ensak.ticketing_system.Entities.Statut.EN_COURS
)
""")
   // Count tickets currently assigned to an agent
    long countOpenTicketsAssignedToAgent(
            @Param("agentId") Long agentId
    );

    List<Ticket> findByOrganisationOrganisationId(Long organisationId, Sort sort);
    //find tickets based on user id
    List<Ticket> findByDemandeurId(Long id, Sort sort);

    @Query("""
SELECT t FROM Ticket t ORDER BY CASE
    WHEN t.statut = 'RESOLU' THEN 1
    ELSE 0
END,
t.dateCreation DESC
""")
    List<Ticket> findAllOrdered();
//Count tickets by status
    long countByStatut(Statut statut);
   // Count tickets assigned to an agent
    long countByAgent(Users agent);
  //  Count tickets assigned to an agent with a given status
    long countByAgentAndStatut(
            Users agent,
            Statut statut);
    //Count tickets without an agent
    long countByAgentIsNull();
  //  countByAgentIsNotNull();
    long countByAgentIsNotNull();
    List<Ticket> findTop5ByOrderByDateCreationDesc();
   // ticketRepository.count(); is already created by jpa Count all tickets

    long countByDemandeurId(Long demandeurId);
    long countByDemandeurIdAndStatut(Long demandeurId, Statut statut);
    long countByDemandeurIdAndPriorite(Long demandeurId, Priorite priorite);

    @Query("""
SELECT COUNT(t)
FROM Ticket t
WHERE t.demandeur.id = :id
AND t.statut <> 'RESOLU'
""")
    long countOpenTickets(@Param("id") Long id);
    Optional<Ticket> findFirstByDemandeurIdOrderByDateCreationAsc(Long id);
    Optional<Ticket> findFirstByDemandeurIdOrderByDateMiseAJourDesc(Long id);
}
