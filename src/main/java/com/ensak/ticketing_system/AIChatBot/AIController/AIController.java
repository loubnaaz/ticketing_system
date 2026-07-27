package com.ensak.ticketing_system.AIChatBot.AIController;

import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatRequest;
import com.ensak.ticketing_system.AIChatBot.AIDTO.ChatResponse;
import com.ensak.ticketing_system.AIChatBot.AIService.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT','DEMANDEUR')")
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @RequestBody ChatRequest request) {

        ChatResponse response = aiService.chat(request);

        return ResponseEntity.ok(response);

    }

}