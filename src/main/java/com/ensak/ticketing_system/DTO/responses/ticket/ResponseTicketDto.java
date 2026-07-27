package com.ensak.ticketing_system.DTO.responses.ticket;

import com.ensak.ticketing_system.DTO.responses.PieceJointe.PieceJointeResponseDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class ResponseTicketDto {
    private Long responseId;

    private String message;

    private Date createdAt;

    private Long senderId;

    private String senderNom;

    private List<PieceJointeResponseDTO> piecesJointes;
}
