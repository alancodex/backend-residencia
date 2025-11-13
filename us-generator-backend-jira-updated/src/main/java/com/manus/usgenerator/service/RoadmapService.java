package com.manus.usgenerator.service;

import com.manus.usgenerator.integration.ai.AIProcessor;
import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.repository.UserStoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoadmapService {

    private final UserStoryRepository userStoryRepository;
    private final AIProcessor aiProcessor;

    @Autowired
    public RoadmapService(UserStoryRepository userStoryRepository, AIProcessor aiProcessor) {
        this.userStoryRepository = userStoryRepository;
        this.aiProcessor = aiProcessor;
    }

    /**
     * HU005 - Criação de Roadmap Inicial com sugestão de prioridades.
     * HU009 - Sugestões para um Backlog Organizado.
     * @return Lista de User Stories com prioridades sugeridas.
     */
    @Transactional
    public List<UserStory> generateRoadmapAndOrganizeBacklog() {
        List<UserStory> allStories = userStoryRepository.findAll();
        if (allStories.isEmpty()) {
            return allStories;
        }

        // A lógica de priorização e organização está no AIProcessor (HU005, HU009)
        List<UserStory> prioritizedStories = aiProcessor.suggestRoadmapAndBacklog(allStories);

        // Salvar as prioridades sugeridas no banco de dados
        return userStoryRepository.saveAll(prioritizedStories);
    }
}
