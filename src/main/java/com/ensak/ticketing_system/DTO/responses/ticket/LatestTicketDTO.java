package com.ensak.ticketing_system.DTO.responses.ticket;

import com.ensak.ticketing_system.Entities.Statut;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LatestTicketDTO{

    private Long ticketId;

    private String sujet;

    private Statut statut;

    private Date dateCreation;

}