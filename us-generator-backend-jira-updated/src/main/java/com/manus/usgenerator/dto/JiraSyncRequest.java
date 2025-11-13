package com.manus.usgenerator.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class JiraSyncRequest {
    @NotNull(message = "A lista de IDs das histórias de usuário não pode ser nula.")
    private List<Long> userStoryIds;
    @NotNull(message = "O ID do projeto no Jira é obrigatório.")
    private String jiraProjectId;
}
