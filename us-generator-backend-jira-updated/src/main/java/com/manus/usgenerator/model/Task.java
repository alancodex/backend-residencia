package com.manus.usgenerator.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Lob
    private String description;

    private String assignee; // Responsável pela tarefa (HU003)
    private boolean isBrokenDown; // Indica se a tarefa foi gerada por quebra (HU004)
    private String jiraIssueKey; // Chave do ticket no Jira, se sincronizado (HU002)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_story_id", nullable = false)
    private UserStory userStory;
}
