package com.ensak.ticketing_system.DTO.responses.Dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AgentDashboardDTO {

    private long handledTickets;

    private long pendingTickets;

    private long resolvedTickets;

    private long assignedTickets;

}
