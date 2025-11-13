package com.manus.usgenerator.service;

import com.manus.usgenerator.integration.jira.JiraClient;
import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.model.Task;
import com.manus.usgenerator.repository.UserStoryRepository;
import com.manus.usgenerator.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JiraSyncService {

    private final UserStoryRepository userStoryRepository;
    private final TaskRepository taskRepository;
    private final JiraClient jiraClient;

    @Autowired
    public JiraSyncService(UserStoryRepository userStoryRepository, TaskRepository taskRepository, JiraClient jiraClient) {
        this.userStoryRepository = userStoryRepository;
        this.taskRepository = taskRepository;
        this.jiraClient = jiraClient;
    }

    /**
     * HU002 - Sincronização para o Backlog do Jira.
     * Sincroniza as User Stories e suas Tasks associadas com o Jira.
     * @param userStoryIds IDs das User Stories a serem sincronizadas.
     * @param projectId ID do projeto no Jira.
     * @return Lista de User Stories sincronizadas.
     */
    @Transactional
    public List<UserStory> syncStoriesToJira(List<Long> userStoryIds, String projectId) {
        List<UserStory> storiesToSync = userStoryRepository.findAllById(userStoryIds);

        storiesToSync.forEach(story -> {
            // 1. Sincronizar a User Story
            String storyJiraKey = jiraClient.syncUserStory(story, projectId);
            story.setJiraIssueKey(storyJiraKey);

            // 2. Sincronizar as Tasks associadas
            if (story.getTasks() != null) {
                story.getTasks().forEach(task -> {
                    String taskJiraKey = jiraClient.syncTask(task, projectId);
                    task.setJiraIssueKey(taskJiraKey);
                    taskRepository.save(task);
                });
            }
            userStoryRepository.save(story);
        });

        return storiesToSync;
    }
}
