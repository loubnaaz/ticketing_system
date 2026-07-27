package com.ensak.ticketing_system.AIChatBot.AIKnowledge.importer;

import com.ensak.ticketing_system.AIChatBot.AIKnowledge.dto.WordPressPageDTO;
import com.ensak.ticketing_system.AIChatBot.AIKnowledge.model.KnowledgeDocument;
import com.ensak.ticketing_system.AIChatBot.AIKnowledge.service.KnowledgeService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//@Service
//@RequiredArgsConstructor
public class WordPressImporter {

  /*    private final RestTemplate restTemplate;

  private final KnowledgeService knowledgeService;

    @PostConstruct
    public void importPages() {

        String url = "https://support.mypyli-hr.com/wp-json/wp/v2/pages?per_page=100";

        WordPressPageDTO[] pages =
                restTemplate.getForObject(
                        url,
                        WordPressPageDTO[].class
                );

        if (pages == null) {
            return;
        }

        for (WordPressPageDTO page : pages) {

            KnowledgeDocument document = new KnowledgeDocument();

            document.setId(page.getId());

            document.setTitle(page.getTitle().getRendered());

            document.setUrl(page.getLink());

          /*  document.setContent(
                    Jsoup.parse(page.getContent().getRendered()).text()
            );

            knowledgeRepository.save(document);

        }

        System.out.println("Knowledge imported: "
                + knowledgeService.getDocuments().size()
                + " pages");

    }*/

}
