package com.ensak.ticketing_system.DTO.requests.ticket;

import com.ensak.ticketing_system.Entities.Priorite;
import com.ensak.ticketing_system.Entities.Statut;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class TicketRequestDto {

        private String sujet;
        private String description;
       // private Statut statut;
        private Priorite priorite;
        private Long demandeurId;
       // private Date dateCreation;
       /* private String demandeurNom;
        private String agentNom;

        private String organisationNom;

       private Long agentId;
        private Long organisationId;
        private Long pjId;*/



}
