package com.ensak.ticketing_system.AIChatBot.AIService;

import com.ensak.ticketing_system.AIChatBot.model.Conversation;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
//for the conversation history
public class ConversationService {

    private final Map<String, Conversation> conversations = new HashMap<>();

    public Conversation getConversation(String id){
       // every conversation has an ID
        return conversations.computeIfAbsent(id, key -> {

            Conversation conversation = new Conversation();

            conversation.setId(id);

            return conversation;

        });

    }

}
