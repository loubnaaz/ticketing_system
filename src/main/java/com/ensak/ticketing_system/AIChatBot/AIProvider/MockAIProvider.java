package com.ensak.ticketing_system.AIChatBot.AIProvider;

import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatRequest;
import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatResponse;
import org.springframework.stereotype.Component;

@Component
public class MockAIProvider implements AIProvider{

    @Override
    public ChatResponse generateResponse(ChatRequest request) {

        String message = request.getMessage().toLowerCase();

        if (message.contains("password")) {
            return new ChatResponse(
                    "To reset your password, click on 'Forgot Password' on the login page."
            );
        }

        if (message.contains("leave")) {
            return new ChatResponse(
                    "Please check your leave balance in the Leave module or contact your HR administrator."
            );
        }

        if (message.contains("hello") || message.contains("hi")) {
            return new ChatResponse(
                    "this is backend Hello! I'm the MyPYLI AI Assistant. How can I help you today?"
            );
        }

        return new ChatResponse(
                "I'm still under development. I couldn't find an answer to your question yet."
        );
    }
}
