package com.ensak.ticketing_system.DTO.requests.ticket;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class TicketResponseRequestDto {

    @NotBlank(message = "Le message est obligatoire")
    private String message;


}
