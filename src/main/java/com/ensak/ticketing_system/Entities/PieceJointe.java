package com.ensak.ticketing_system.Entities;

import jakarta.persistence.*;
@Entity
public class PieceJointe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pjId;

    private String nomOriginal;
    private String nomStocke;
    private String typeFichier;
    private Long taille;
    private String url;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticketId", nullable = false)
    private Ticket ticket;

    public PieceJointe() {
    }

    public PieceJointe(Long pjId, String nomOriginal, String nomStocke, String typeFichier, Long taille, String url, Ticket ticket) {
        this.pjId = pjId;
        this.nomOriginal = nomOriginal;
        this.nomStocke = nomStocke;
        this.typeFichier = typeFichier;
        this.taille = taille;
        this.url = url;
        this.ticket = ticket;
    }

    public Long getPjId() {
        return pjId;
    }

    public void setPjId(Long pjId) {
        this.pjId = pjId;
    }

    public String getNomOriginal() {
        return nomOriginal;
    }

    public void setNomOriginal(String nomOriginal) {
        this.nomOriginal = nomOriginal;
    }

    public String getNomStocke() {
        return nomStocke;
    }

    public void setNomStocke(String nomStocke) {
        this.nomStocke = nomStocke;
    }

    public String getTypeFichier() {
        return typeFichier;
    }

    public void setTypeFichier(String typeFichier) {
        this.typeFichier = typeFichier;
    }

    public Long getTaille() {
        return taille;
    }

    public void setTaille(Long taille) {
        this.taille = taille;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}
