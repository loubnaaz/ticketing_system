package com.ensak.ticketing_system.DTO.responses.user;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomerProfileDTO {
    // User information
    private Long id;
    private String lastName;
    private String firstName;
    private String email;
    private String role;
    private String organisation;

    // Statistics
    private long totalTickets;
    private long openTickets;
    private long resolvedTickets;
    private long criticalTickets;

    private Date firstTicket;
    private Date lastActivity;



    // private List<ActivityDTO> activities;
    // private List<TicketSummaryDTO> recentTickets;


}
