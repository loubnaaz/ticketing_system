package com.ensak.ticketing_system.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Organisation {
    @OneToMany(mappedBy = "organisation")
    @JsonIgnore
    private List<Users> users = new ArrayList<>();


    // ===== TICKETS =====
    @OneToMany(mappedBy = "organisation")
    @JsonIgnore
    private List<Ticket> tickets = new ArrayList<>();


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long organisationId;

    @Column(nullable = false, unique = true)
    private String nom;

    private String adresse;

    private String telephone;

    private String email;

    @CreationTimestamp
    @Column(updatable = false)
    private Date creationDate;
    private boolean active = true;


}
