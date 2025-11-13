package com.manus.usgenerator.service;

import com.manus.usgenerator.integration.ai.AIProcessor;
import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.model.Task;
import com.manus.usgenerator.repository.UserStoryRepository;
import com.manus.usgenerator.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StoryGenerationService {

    private final UserStoryRepository userStoryRepository;
    private final TaskRepository taskRepository;
    private final AIProcessor aiProcessor;

    @Autowired
    public StoryGenerationService(UserStoryRepository userStoryRepository, TaskRepository taskRepository, AIProcessor aiProcessor) {
        this.userStoryRepository = userStoryRepository;
        this.taskRepository = taskRepository;
        this.aiProcessor = aiProcessor;
    }

    /**
     * HU001 - Criação Automática de Histórias de Usuário a partir do upload de documentos.
     * @param documentContent Conteúdo do documento de requisitos.
     * @return Lista de User Stories salvas.
     */
    @Transactional
    public List<UserStory> generateStoriesFromDocument(String documentContent) {
        // 1. Chamar a IA para gerar as histórias e tarefas
        List<UserStory> generatedStories = aiProcessor.generateStoriesFromDocument(documentContent);

        // 2. Persistir as histórias e tarefas no banco de dados
        generatedStories.forEach(story -> {
            story.setSourceDocument("Uploaded Document"); // Marca a origem
            userStoryRepository.save(story);
            if (story.getTasks() != null) {
                story.getTasks().forEach(task -> task.setUserStory(story));
                taskRepository.saveAll(story.getTasks());
            }
        });

        // 3. Aplicar as HUs de análise e refinamento (HU007, HU008)
        generatedStories.forEach(story -> {
            aiProcessor.analyzeRequirements(story); // HU007
            aiProcessor.refineRequirements(story); // HU008
            userStoryRepository.save(story);
        });

        // 4. Aplicar as HUs de roadmap e backlog (HU005, HU009)
        return aiProcessor.suggestRoadmapAndBacklog(generatedStories);
    }

    /**
     * HU003 - Permitir Edição de Tarefas na Interface do aplicativo.
     * @param taskId ID da tarefa a ser editada.
     * @param updatedTask Dados atualizados da tarefa (título, descrição, responsável).
     * @return A tarefa atualizada.
     */
    @Transactional
    public Task editTask(Long taskId, Task updatedTask) {
        Optional<Task> existingTask = taskRepository.findById(taskId);
        if (existingTask.isEmpty()) {
            throw new RuntimeException("Task not found with ID: " + taskId);
        }

        Task task = existingTask.get();
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setAssignee(updatedTask.getAssignee());

        return taskRepository.save(task);
    }

    /**
     * HU004 - Sugestão de Quebra de Tarefas.
     * @param storyId ID da história de usuário a ser quebrada.
     * @return Lista de novas tarefas geradas pela quebra.
     */
    @Transactional
    public List<Task> suggestTaskBreakdown(Long storyId) {
        Optional<UserStory> existingStory = userStoryRepository.findById(storyId);
        if (existingStory.isEmpty()) {
            throw new RuntimeException("User Story not found with ID: " + storyId);
        }

        UserStory story = existingStory.get();
        List<Task> newTasks = aiProcessor.suggestTaskBreakdown(story);

        newTasks.forEach(task -> task.setUserStory(story));
        return taskRepository.saveAll(newTasks);
    }

    public List<UserStory> getAllStories() {
        return userStoryRepository.findAll();
    }
}
