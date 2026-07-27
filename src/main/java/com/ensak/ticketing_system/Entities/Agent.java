package com.ensak.ticketing_system.Entities;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Agent  extends Users{

    private boolean available;


}

