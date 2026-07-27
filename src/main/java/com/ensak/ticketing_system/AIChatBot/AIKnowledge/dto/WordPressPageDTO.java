package com.ensak.ticketing_system.AIChatBot.AIKnowledge.dto;

import lombok.Data;

@Data
public class WordPressPageDTO {

    private Long id;

    private String link;

    private TitleDTO title;

    private ContentDTO content;

}
