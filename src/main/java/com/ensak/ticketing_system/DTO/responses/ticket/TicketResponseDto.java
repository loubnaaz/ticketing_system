package com.ensak.ticketing_system.DTO.responses.ticket;

import com.ensak.ticketing_system.DTO.responses.PieceJointe.PieceJointeResponseDTO;
import com.ensak.ticketing_system.Entities.Priorite;
import com.ensak.ticketing_system.Entities.Statut;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Setter
@Getter
public class TicketResponseDto {

    private Long ticketId;

    private String sujet;

    private String description;

    private Statut statut;

    private Priorite priorite;

    private Date dateCreation;
    private Date dateMiseAJour;

    // demandeur
    private Long demandeurId;
    private String demandeurNom;

    // agent
    private Long agentId;
    private String agentNom;

    // organisation
    private Long organisationId;
    private String organisationNom;

    private List<PieceJointeResponseDTO> piecesJointes;
}
