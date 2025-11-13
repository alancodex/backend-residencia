package com.manus.usgenerator.integration.jira;

import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.model.Task;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.Base64;

@Component
public class JiraClient {

    private final WebClient webClient;

    @Value("${jira.api.url}")
    private String jiraApiUrl;

    @Value("${jira.api.email}")
    private String jiraApiEmail; // Email do usuário para autenticação

    @Value("${jira.api.token}")
    private String jiraApiToken; // Token de API gerado no Jira

    public JiraClient(WebClient.Builder webClientBuilder,
                      @Value("${jira.api.url}") String jiraApiUrl,
                      @Value("${jira.api.email}") String jiraApiEmail,
                      @Value("${jira.api.token}") String jiraApiToken) {

        // Autenticação Basic (Email:Token)
        String auth = jiraApiEmail + ":" + jiraApiToken;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        String authHeader = "Basic " + encodedAuth;

        this.webClient = webClientBuilder.baseUrl(jiraApiUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, authHeader)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    /**
     * Cria um ticket (User Story ou Task) no Jira usando a REST API v3.
     * @param summary Título do ticket.
     * @param description Descrição do ticket.
     * @param issueType Tipo de ticket (Story, Task, Bug, etc.).
     * @param projectId Chave do projeto no Jira (ex: PROJ).
     * @return A chave do ticket gerado (ex: PROJ-123).
     */
    public String createJiraIssue(String summary, String description, String issueType, String projectId) {
        JiraIssueRequest requestBody = JiraIssueRequest.create(summary, description, issueType, projectId);

        try {
            JiraIssueResponse response = webClient.post()
                    .uri("/rest/api/3/issue")
                    .body(Mono.just(requestBody), JiraIssueRequest.class)
                    .retrieve()
                    .bodyToMono(JiraIssueResponse.class)
                    .block(); // Bloqueia para obter o resultado de forma síncrona (pode ser ajustado para assíncrono)

            if (response != null && response.getKey() != null) {
                System.out.println("JIRA: Ticket criado com sucesso: " + response.getKey());
                return response.getKey();
            }
            throw new RuntimeException("Falha ao criar ticket no Jira: Resposta inválida.");

        } catch (WebClientResponseException e) {
            System.err.println("JIRA: Erro ao chamar a API do Jira: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            throw new RuntimeException("Erro de integração com o Jira: " + e.getMessage(), e);
        } catch (Exception e) {
            System.err.println("JIRA: Erro inesperado: " + e.getMessage());
            throw new RuntimeException("Erro inesperado ao criar ticket no Jira.", e);
        }
    }

    /**
     * HU002 - Sincronização para o Backlog do Jira.
     * @param story A User Story a ser sincronizada.
     * @param projectId Chave do projeto no Jira.
     * @return A chave do ticket do Jira.
     */
    public String syncUserStory(UserStory story, String projectId) {
        String issueKey = createJiraIssue(story.getTitle(), story.getDescription(), "Story", projectId);
        story.setJiraIssueKey(issueKey);
        return issueKey;
    }

    /**
     * Sincroniza uma Task com o Jira.
     * @param task A Task a ser sincronizada.
     * @param projectId Chave do projeto no Jira.
     * @return A chave do ticket do Jira.
     */
    public String syncTask(Task task, String projectId) {
        String issueKey = createJiraIssue(task.getTitle(), task.getDescription(), "Task", projectId);
        task.setJiraIssueKey(issueKey);
        return issueKey;
    }
}
