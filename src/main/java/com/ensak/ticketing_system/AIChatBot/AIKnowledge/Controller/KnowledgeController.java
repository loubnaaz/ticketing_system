package com.ensak.ticketing_system.AIChatBot.AIKnowledge.Controller;

import com.ensak.ticketing_system.AIChatBot.AIKnowledge.model.KnowledgeDocument;
import com.ensak.ticketing_system.AIChatBot.AIKnowledge.service.KnowledgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@RestController
//@RequestMapping("/api/knowledge")
//@RequiredArgsConstructor
public class KnowledgeController {
/*
    private final KnowledgeService knowledgeService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT','DEMANDEUR')")
    public List<KnowledgeDocument> getKnowledge(){

        return knowledgeService.getDocuments();

    }*/

}