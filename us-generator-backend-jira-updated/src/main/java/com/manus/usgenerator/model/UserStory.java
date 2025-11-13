package com.manus.usgenerator.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Lob
    @Column(nullable = false)
    private String description;

    private String complexity; // Baseado na HU007
    private String dependencies; // Baseado na HU007
    private String priority; // Baseado na HU005 (Roadmap)

    private String sourceDocument; // Referência ao documento que gerou a história (HU001)
    private String jiraIssueKey; // Chave do ticket no Jira, se sincronizado (HU002)

    @OneToMany(mappedBy = "userStory", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks;
}
