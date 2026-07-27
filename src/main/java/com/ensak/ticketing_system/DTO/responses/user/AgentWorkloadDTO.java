package com.ensak.ticketing_system.DTO.responses.user;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AgentWorkloadDTO {

    private Long agentId;

    private String firstName;

    private String lastName;

    private long openTickets;

}