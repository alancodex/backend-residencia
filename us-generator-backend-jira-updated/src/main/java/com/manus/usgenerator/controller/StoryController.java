package com.manus.usgenerator.controller;

import com.manus.usgenerator.dto.DocumentUploadRequest;
import com.manus.usgenerator.dto.TaskEditRequest;
import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.model.Task;
import com.manus.usgenerator.service.StoryGenerationService;
import com.manus.usgenerator.service.RoadmapService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stories")
public class StoryController {

    private final StoryGenerationService storyGenerationService;
    private final RoadmapService roadmapService;

    @Autowired
    public StoryController(StoryGenerationService storyGenerationService, RoadmapService roadmapService) {
        this.storyGenerationService = storyGenerationService;
        this.roadmapService = roadmapService;
    }

    /**
     * HU001 - Criação Automática de Histórias de Usuário a partir do upload de documentos.
     * @param request Contém o conteúdo do documento.
     * @return Lista de User Stories geradas.
     */
    @PostMapping("/generate")
    public ResponseEntity<List<UserStory>> generateStories(@Valid @RequestBody DocumentUploadRequest request) {
        List<UserStory> stories = storyGenerationService.generateStoriesFromDocument(request.getDocumentContent());
        return new ResponseEntity<>(stories, HttpStatus.CREATED);
    }

    /**
     * HU003 - Permitir Edição de Tarefas na Interface do aplicativo.
     * @param taskId ID da tarefa a ser editada.
     * @param request Dados atualizados da tarefa.
     * @return A tarefa atualizada.
     */
    @PutMapping("/tasks/{taskId}")
    public ResponseEntity<Task> editTask(@PathVariable Long taskId, @Valid @RequestBody TaskEditRequest request) {
        Task updatedTask = new Task();
        updatedTask.setTitle(request.getTitle());
        updatedTask.setDescription(request.getDescription());
        updatedTask.setAssignee(request.getAssignee());

        Task result = storyGenerationService.editTask(taskId, updatedTask);
        return ResponseEntity.ok(result);
    }

    /**
     * HU004 - Sugestão de Quebra de Tarefas.
     * @param storyId ID da história de usuário a ser quebrada.
     * @return Lista de novas tarefas geradas.
     */
    @PostMapping("/{storyId}/breakdown")
    public ResponseEntity<List<Task>> suggestTaskBreakdown(@PathVariable Long storyId) {
        List<Task> newTasks = storyGenerationService.suggestTaskBreakdown(storyId);
        return new ResponseEntity<>(newTasks, HttpStatus.CREATED);
    }

    /**
     * HU005, HU009 - Criação de Roadmap Inicial e Sugestões para um Backlog Organizado.
     * @return Lista de User Stories com prioridades sugeridas.
     */
    @GetMapping("/roadmap")
    public ResponseEntity<List<UserStory>> generateRoadmap() {
        List<UserStory> prioritizedStories = roadmapService.generateRoadmapAndOrganizeBacklog();
        return ResponseEntity.ok(prioritizedStories);
    }

    @GetMapping
    public ResponseEntity<List<UserStory>> getAllStories() {
        return ResponseEntity.ok(storyGenerationService.getAllStories());
    }
}
