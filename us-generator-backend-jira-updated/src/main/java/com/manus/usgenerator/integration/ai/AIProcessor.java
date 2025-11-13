package com.manus.usgenerator.integration.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.manus.usgenerator.model.UserStory;
import com.manus.usgenerator.model.Task;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
public class AIProcessor {

    private final OkHttpClient client;
    private final ObjectMapper objectMapper;

    @Value("${ai.api.url}")
    private String aiApiUrl;

    @Value("${ai.api.key}")
    private String aiApiKey;

    public AIProcessor() {
        this.client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Simula a chamada a um LLM para gerar User Stories e Tasks a partir de um documento.
     * @param documentContent O conteúdo do documento de requisitos.
     * @return Uma lista de UserStory geradas.
     */
    public List<UserStory> generateStoriesFromDocument(String documentContent) {
        // Na implementação real, esta função faria uma chamada à API do LLM
        // com um prompt que inclui o documentContent e espera um JSON estruturado.
        // Aqui, simulamos o retorno para fins de estrutura do projeto.

        System.out.println("AI: Processando documento para gerar histórias...");

        // Simulação de retorno de dados estruturados
        UserStory story1 = new UserStory(
                null,
                "HU001: Criação Automática de Histórias",
                "Como um Desenvolvedor, eu quero que o sistema crie histórias de usuário e tarefas automaticamente a partir do documento que eu fizer o upload, para eliminar a criação manual.",
                "Média",
                "Nenhuma",
                "Alta",
                "Documento Inicial",
                null,
                null
        );

        Task task1_1 = new Task(null, "Implementar endpoint de upload", "Criar o controller e service para receber o arquivo.", "Backend Team", false, null, story1);
        Task task1_2 = new Task(null, "Integrar com AIProcessor", "Chamar o AIProcessor com o conteúdo do documento.", "Backend Team", false, null, story1);
        story1.setTasks(Arrays.asList(task1_1, task1_2));

        return Arrays.asList(story1);
    }

    /**
     * Simula a chamada a um LLM para quebrar uma User Story grande em Tasks menores (HU004).
     * @param story A User Story a ser quebrada.
     * @return Uma lista de Tasks menores.
     */
    public List<Task> suggestTaskBreakdown(UserStory story) {
        System.out.println("AI: Sugerindo quebra de tarefas para a história: " + story.getTitle());
        // Simulação de retorno
        return Arrays.asList(
                new Task(null, "Sub-tarefa A da Quebra", "Detalhe da sub-tarefa A.", "Backend Team", true, null, story),
                new Task(null, "Sub-tarefa B da Quebra", "Detalhe da sub-tarefa B.", "Backend Team", true, null, story)
        );
    }

    /**
     * Simula a chamada a um LLM para analisar complexidade e dependências (HU007).
     * @param story A User Story a ser analisada.
     * @return Um objeto com as sugestões de complexidade e dependências.
     */
    public UserStory analyzeRequirements(UserStory story) {
        System.out.println("AI: Analisando requisitos para a história: " + story.getTitle());
        // Simulação de retorno
        story.setComplexity("Alta (Requer Integração Externa)");
        story.setDependencies("Depende da API do Jira");
        return story;
    }

    /**
     * Simula a chamada a um LLM para refinar a descrição da User Story (HU008).
     * @param story A User Story a ser refinada.
     * @return A User Story com a descrição refinada.
     */
    public UserStory refineRequirements(UserStory story) {
        System.out.println("AI: Refinando requisitos para a história: " + story.getTitle());
        // Simulação de retorno
        story.setDescription(story.getDescription() + "\n\n[Refinamento da IA: A descrição foi ajustada para reduzir a ambiguidade no processo de upload.]");
        return story;
    }

    /**
     * Simula a chamada a um LLM para sugerir prioridades e roadmap (HU005, HU009).
     * @param stories A lista de User Stories.
     * @return A lista de User Stories com prioridades sugeridas.
     */
    public List<UserStory> suggestRoadmapAndBacklog(List<UserStory> stories) {
        System.out.println("AI: Sugerindo roadmap e organização de backlog.");
        // Simulação de retorno
        stories.get(0).setPriority("Prioridade 1 - Core Feature");
        // ... lógica para as outras histórias
        return stories;
    }
}
