package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.responses.Dashboard.AdminDashboardDTO;
import com.ensak.ticketing_system.DTO.responses.Dashboard.AgentDashboardDTO;
import com.ensak.ticketing_system.DTO.responses.ticket.LatestTicketDTO;
import com.ensak.ticketing_system.DTO.responses.user.AgentWorkloadDTO;
import com.ensak.ticketing_system.Entities.Role;
import com.ensak.ticketing_system.Entities.Statut;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TicketRepository ticketRepository;

    private final UserRepository userRepository;


    public AdminDashboardDTO getAdminDashboard() {

        AdminDashboardDTO dto = new AdminDashboardDTO();

        dto.setTotalTickets(ticketRepository.count());

        dto.setResolvedTickets(
                ticketRepository.countByStatut(Statut.RESOLU));

        dto.setAssignedTickets(
                ticketRepository.countByAgentIsNotNull());

        dto.setUnassignedTickets(
                ticketRepository.countByAgentIsNull());

        dto.setActiveAgents(
                userRepository.countByRole(Role.AGENT));
        long pending =
                ticketRepository.countByStatut(Statut.ASSIGNED)
                        +
                        ticketRepository.countByStatut(Statut.EN_COURS);

        dto.setPendingTickets(pending);

        List<Users> agents =
                userRepository.findByRole(Role.AGENT);

        long busy = 0;

        for (Users agent : agents) {

            if(ticketRepository
                    .countOpenTicketsAssignedToAgent(agent.getId()) > 9){

                busy++;
            }

        }

        dto.setBusyAgents(busy);

        dto.setAvailableAgents(
                dto.getActiveAgents()-busy);
        return dto;

    }

    public AgentDashboardDTO getAgentDashboard(Users agent){

        AgentDashboardDTO dto =
                new AgentDashboardDTO();

        dto.setHandledTickets(
                ticketRepository.countByAgent(agent));

        dto.setResolvedTickets(
                ticketRepository.countByAgentAndStatut(
                        agent,
                        Statut.RESOLU));

        dto.setAssignedTickets(
                ticketRepository.countOpenTicketsAssignedToAgent(
                        agent.getId()));

        dto.setPendingTickets(
                ticketRepository.countOpenTicketsAssignedToAgent(
                        agent.getId()));
        return dto;
    }


    public List<AgentWorkloadDTO> getAgentWorkload(){

        List<Users> agents =
                userRepository.findByRole(Role.AGENT);
        List<AgentWorkloadDTO> workload =
                new ArrayList<>();
        for(Users agent : agents){
            long nb =
                    ticketRepository
                            .countOpenTicketsAssignedToAgent(
                                    agent.getId());
            workload.add(
                    new AgentWorkloadDTO(
                            agent.getId(),
                            agent.getFirstName(),
                            agent.getLastName(),
                            nb
                    )
            );
        }
        workload.sort(
                Comparator.comparingLong(
                                AgentWorkloadDTO::getOpenTickets)
                        .reversed()
        );
        return workload;
    }

    public List<LatestTicketDTO> getLatestTickets(){

        return ticketRepository

                .findTop5ByOrderByDateCreationDesc()

                .stream()

                .map(ticket->

                        new LatestTicketDTO(

                                ticket.getTicketId(),

                                ticket.getSujet(),

                                ticket.getStatut(),

                                ticket.getDateCreation()

                        )

                )

                .toList();

    }
}