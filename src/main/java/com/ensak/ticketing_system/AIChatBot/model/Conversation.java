package com.ensak.ticketing_system.AIChatBot.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Conversation {

    private String id;

    private List<Message> messages = new ArrayList<>();

}
