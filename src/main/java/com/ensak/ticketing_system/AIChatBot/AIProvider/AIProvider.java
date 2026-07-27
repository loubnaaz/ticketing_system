package com.ensak.ticketing_system.AIChatBot.AIProvider;
import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatRequest;
import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatResponse;

public interface AIProvider {
    //Any AI provider must know how to receive a ChatRequest and generateResponse
    ChatResponse generateResponse(ChatRequest request);
}
