package com.ensak.ticketing_system.DTO;

import com.ensak.ticketing_system.Entities.Priorite;
import com.ensak.ticketing_system.Entities.Statut;
import java.util.Date;
import java.util.List;

public class TicketDTO {

    private Long ticketId;
    private String sujet;
    private String description;
    private Statut statut;
    private Priorite priorite;
    private Date dateCreation;
    private Date dateMiseAJour;
    private List<PieceJointeDTO> piecesJointes;


    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public Priorite getPriorite() {
        return priorite;
    }

    public void setPriorite(Priorite priorite) {
        this.priorite = priorite;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Date getDateMiseAJour() {
        return dateMiseAJour;
    }

    public void setDateMiseAJour(Date dateMiseAJour) {
        this.dateMiseAJour = dateMiseAJour;
    }

    public List<PieceJointeDTO> getPiecesJointes() {
        return piecesJointes;
    }

    public void setPiecesJointes(List<PieceJointeDTO> piecesJointes) {
        this.piecesJointes = piecesJointes;
    }
}
