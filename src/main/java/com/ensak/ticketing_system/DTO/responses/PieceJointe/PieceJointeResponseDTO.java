package com.ensak.ticketing_system.DTO.responses.PieceJointe;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PieceJointeResponseDTO {
    private String nomOriginal;
    private String url;
    private String typeFichier;
    private Long taille;

    private String nomStocke;

}
