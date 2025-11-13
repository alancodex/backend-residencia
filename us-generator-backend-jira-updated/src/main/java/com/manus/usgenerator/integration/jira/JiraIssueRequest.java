package com.manus.usgenerator.integration.jira;

import lombok.Data;
import java.util.Map;

/**
 * DTO para a requisição de criação de um Issue no Jira (POST /rest/api/3/issue).
 * A estrutura é simplificada para os campos essenciais.
 */
@Data
public class JiraIssueRequest {
    private Map<String, Object> fields;

    public static JiraIssueRequest create(String summary, String description, String issueType, String projectId) {
        JiraIssueRequest request = new JiraIssueRequest();
        
        // Estrutura básica para o corpo da requisição do Jira
        Map<String, Object> fields = Map.of(
            "project", Map.of("key", projectId),
            "summary", summary,
            "description", Map.of(
                "type", "doc",
                "version", 1,
                "content", new Object[]{
                    Map.of(
                        "type", "paragraph",
                        "content", new Object[]{
                            Map.of("type", "text", "text", description)
                        }
                    )
                }
            ),
            "issuetype", Map.of("name", issueType)
        );
        
        request.setFields(fields);
        return request;
    }
}
