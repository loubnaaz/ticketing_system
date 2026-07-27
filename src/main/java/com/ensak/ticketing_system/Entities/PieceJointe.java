package com.ensak.ticketing_system.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class PieceJointe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pjId;

    private String nomOriginal;
    private String nomStocke;
    private String typeFichier;
    private Long taille;
    private String url;

    @ManyToOne
    @JoinColumn(name="response_id")
    private TicketResponse response;

    @ManyToOne
    @JoinColumn(name="ticket_id")
    private Ticket ticket;


    public PieceJointe() {
    }

    public PieceJointe(Long pjId, String nomOriginal, String nomStocke, String typeFichier, Long taille, String url) {
        this.pjId = pjId;
        this.nomOriginal = nomOriginal;
        this.nomStocke = nomStocke;
        this.typeFichier = typeFichier;
        this.taille = taille;
        this.url = url;

    }


}
