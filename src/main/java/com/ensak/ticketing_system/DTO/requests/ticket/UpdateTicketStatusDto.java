package com.ensak.ticketing_system.DTO.requests.ticket;

import com.ensak.ticketing_system.Entities.Statut;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTicketStatusDto {
    private Statut statut;


}
