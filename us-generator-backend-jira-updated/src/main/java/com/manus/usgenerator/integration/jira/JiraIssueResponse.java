package com.manus.usgenerator.integration.jira;

import lombok.Data;

/**
 * DTO para a resposta de criação de um Issue no Jira.
 */
@Data
public class JiraIssueResponse {
    private String id;
    private String key; // A chave do ticket (ex: PROJ-123)
    private String self;
}
