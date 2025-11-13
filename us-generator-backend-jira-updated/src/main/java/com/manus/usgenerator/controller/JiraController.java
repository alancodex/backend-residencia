package com.manus.usgenerator.controller;

import com.manus.usgenerator.dto.JiraSyncRequest;
import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.service.JiraSyncService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jira")
public class JiraController {

    private final JiraSyncService jiraSyncService;

    @Autowired
    public JiraController(JiraSyncService jiraSyncService) {
        this.jiraSyncService = jiraSyncService;
    }

    /**
     * HU002 - Sincronização para o Backlog do Jira.
     * @param request Contém os IDs das histórias e o ID do projeto no Jira.
     * @return Lista de User Stories sincronizadas com a chave do Jira preenchida.
     */
    @PostMapping("/sync")
    public ResponseEntity<List<UserStory>> syncToJira(@Valid @RequestBody JiraSyncRequest request) {
        List<UserStory> syncedStories = jiraSyncService.syncStoriesToJira(
                request.getUserStoryIds(),
                request.getJiraProjectId()
        );
        return ResponseEntity.ok(syncedStories);
    }
}
