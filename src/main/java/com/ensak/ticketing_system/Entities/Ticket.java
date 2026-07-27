package com.ensak.ticketing_system.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    private String sujet;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priorite priorite;


    @CreationTimestamp
    @Column(updatable = false)
    private Date dateCreation;

    @UpdateTimestamp
    private Date dateMiseAJour;

    //fetch lazy means “Hibernate will NOT load pieces jointes unless I explicitly ask for them.”
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.PERSIST, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PieceJointe> piecesJointes = new ArrayList<>();


    @OneToMany( mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TicketResponse> responses = new ArrayList<>();

    // ===== DEMANDEUR =====
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demandeur_id")
    private Users demandeur;

    // ===== AGENT ASSIGNE =====
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id")
    private Users agent;

    // ===== ORGANISATION =====
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organisation_id")
    private Organisation organisation;


    public Ticket() {
    }

    public Ticket(Long ticketId) {
        this.ticketId = ticketId;
    }

    public Ticket(Long ticketId, String sujet, String description, Statut statut, Priorite priorite, Date dateCreation, Date dateMiseAJour) {
        this.ticketId = ticketId;
        this.sujet = sujet;
        this.description = description;
        this.statut = statut;
        this.priorite = priorite;
        this.dateCreation = dateCreation;
        this.dateMiseAJour = dateMiseAJour;
    }
}

