package com.ensak.ticketing_system.AIChatBot.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Message {

    private String role;

    private String content;

}
