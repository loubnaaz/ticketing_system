package com.ensak.ticketing_system.DTO.responses.Dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminDashboardDTO {

    private long totalTickets;

    private long pendingTickets;

    private long resolvedTickets;

    private long assignedTickets;

    private long unassignedTickets;

    private long activeAgents;

    private long busyAgents;

    private long availableAgents;

}
