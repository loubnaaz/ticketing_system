package com.ensak.ticketing_system.Entities;

import jakarta.persistence.Entity;

@Entity
public class Agent  extends Users{

    private boolean disponible;

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}

