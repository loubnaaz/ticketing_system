package com.ensak.ticketing_system.AIChatBot.AIService;

import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatRequest;
import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatResponse;


import com.ensak.ticketing_system.AIChatBot.AIProvider.AIProvider;
import com.ensak.ticketing_system.AIChatBot.model.Conversation;
import com.ensak.ticketing_system.AIChatBot.model.Message;
import org.springframework.stereotype.Service;

@Service
//orchestrates everything and asks the AI provider to answer using the retrieved knowledge.
public class AIService {
    ConversationService conversationService;
    private final AIProvider aiProvider;

    public AIService(AIProvider aiProvider) {
        this.aiProvider = aiProvider;
    }

    public ChatResponse chat(ChatRequest request) {


        Conversation conversation =
                conversationService.getConversation(
                        request.getConversationId()
                );

        conversation.getMessages().add(

                new Message(
                        "user",
                        request.getMessage()
                )

        );

        ChatResponse response =
                aiProvider.generateResponse(request);

        conversation.getMessages().add(

                new Message(
                        "assistant",
                        response.getAnswer()
                )

        );

        return response;

    }

}