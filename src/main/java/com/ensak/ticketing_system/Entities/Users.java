package com.ensak.ticketing_system.Entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "users")
@Getter
@Setter
public class Users implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(unique = true)
    private String username;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    private String lastName;
    private String firstName;
    private Boolean available;
    @CreationTimestamp
    @Column(updatable = false)
    private Date creationDate;

    @UpdateTimestamp
    private Date dateMiseAJour;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "organisationId", nullable = false)
    private Organisation organisation;

    // ===== TICKETS CREES =====
    @OneToMany(mappedBy = "demandeur")
    private List<Ticket> createdTickets = new ArrayList<>();

    // ===== TICKETS ASSIGNES =====
    @OneToMany(mappedBy = "agent")
    private List<Ticket> assignedTickets = new ArrayList<>();



    @Column(name = "verification_code")
    private String verificationCode;
    @Column(name = "verification_expiration")
    private LocalDateTime verificationCodeExpiresAt;

    @Column(nullable = false)
    private boolean enabled;

    @Column(nullable = false)
    private boolean active = true;


    //constructor for creating an unverified user
    public Users(String username, String email,String password
    ) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
    //default constructor
    public Users(){
    }

    public Users(String username, String email, String lastName, String firstName, Date creationDate,Date dateMiseAJour, Role role, Organisation organisation,Boolean available) {
        this.username = username;
        this.email = email;
        this.lastName = lastName;
        this.firstName = firstName;
        this.creationDate = creationDate;
        this.dateMiseAJour = dateMiseAJour;
        this.role = role;
        this.organisation = organisation;
        this.available = available;

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return List.of(

                new SimpleGrantedAuthority(

                        "ROLE_" + role.name()
                )
        );
    }

    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    //enabled means verified
    @Override
    public boolean isEnabled() {
        return enabled;
    }


}