# Backend do Gerador de Histórias de Usuário (us-generator)

Este projeto implementa o backend para o sistema de geração automática de Histórias de Usuário e integração com o Jira, conforme os requisitos definidos. O projeto é construído com **Java 17** e **Spring Boot 3.2.0**, seguindo uma arquitetura em camadas para garantir a separação de responsabilidades e manutenibilidade.

## 1. Estrutura do Projeto

O projeto segue a estrutura de pacotes padrão do Spring Boot, organizada por camadas:

```
src/main/java/com/manus/usgenerator/
├── config/             # Configurações globais (CORS, Tratamento de Erros)
├── controller/         # Camada de API REST (Endpoints)
├── dto/                # Data Transfer Objects (Entrada e Saída)
├── model/              # Entidades de Domínio (JPA Entities)
├── repository/         # Repositórios de acesso a dados (Spring Data JPA)
├── service/            # Lógica de Negócio e Orquestração
├── integration/        # Clientes para sistemas externos (Jira, AI)
│   ├── ai/
│   └── jira/
└── UsgeneratorApplication.java # Classe principal
```

## 2. Tecnologias Utilizadas

| Tecnologia | Versão | Propósito |
| :--- | :--- | :--- |
| **Java** | 17 | Linguagem de programação principal. |
| **Spring Boot** | 3.2.0 | Framework para desenvolvimento rápido de aplicações Java. |
| **Spring Data JPA** | 3.2.0 | Persistência de dados (Hibernate). |
| **H2 Database** | Runtime | Banco de dados em memória para desenvolvimento e testes. |
| **Lombok** | - | Redução de código boilerplate (Getters, Setters, Construtores). |
| **Spring WebFlux** | 3.2.0 | Cliente reativo (`WebClient`) para integração com APIs externas (Jira). |
| **OkHttp** | 4.12.0 | Cliente HTTP para simulação de integração com LLM (`AIProcessor`). |

## 3. Guia de Implementação e Configuração

### 3.1. Configuração do Ambiente

O projeto utiliza o Maven como gerenciador de dependências. As dependências necessárias estão no arquivo `pom.xml`.

### 3.2. Configuração de Variáveis de Ambiente

O arquivo `src/main/resources/application.properties` contém as configurações iniciais. As chaves de integração com Jira e AI devem ser preenchidas com as credenciais reais:

```properties
# Configurações de Integração (Jira e AI)
jira.api.url=https://your-jira-instance.atlassian.net/rest/api/3
jira.api.token=YOUR_JIRA_API_TOKEN
ai.api.url=https://api.openai.com/v1/chat/completions
ai.api.key=YOUR_AI_API_KEY
```

### 3.3. Execução do Projeto

Para rodar o projeto, utilize o Maven Wrapper:

```bash
# Navegue até o diretório raiz do projeto
cd us-generator-backend

# Compile e empacote o projeto
./mvnw clean package

# Execute o JAR gerado
java -jar target/us-generator-0.0.1-SNAPSHOT.jar
```

O servidor estará acessível em `http://localhost:8080`.

## 4. Endpoints da API REST

A API é dividida em dois controladores principais: `StoryController` e `JiraController`.

### 4.1. StoryController (`/api/stories`)

| Método | Endpoint | Descrição | HUs |
| :--- | :--- | :--- | :--- |
| `POST` | `/generate` | Gera Histórias de Usuário e Tarefas a partir do conteúdo de um documento. | HU001, HU005, HU007, HU008, HU009 |
| `GET` | `/` | Retorna todas as Histórias de Usuário salvas. | - |
| `PUT` | `/tasks/{taskId}` | Edita o título, descrição e responsável de uma Tarefa. | HU003 |
| `POST` | `/{storyId}/breakdown` | Sugere e cria novas Tarefas quebrando uma História de Usuário grande. | HU004 |
| `GET` | `/roadmap` | Retorna todas as Histórias com sugestão de prioridades (Roadmap). | HU005, HU009 |

### 4.2. JiraController (`/api/jira`)

| Método | Endpoint | Descrição | HUs |
| :--- | :--- | :--- | :--- |
| `POST` | `/sync` | Sincroniza uma lista de Histórias de Usuário e suas Tarefas com o Jira. | HU002 |

## 5. Mapeamento de Funcionalidades (HUs)

| HU | Funcionalidade | Componentes Chave |
| :--- | :--- | :--- |
| **HU001** | Criação Automática de Histórias | `StoryGenerationService`, `AIProcessor` |
| **HU002** | Sincronização para o Backlog do Jira | `JiraSyncService`, `JiraClient` |
| **HU003** | Permitir Edição de Tarefas | `StoryGenerationService`, `TaskRepository` |
| **HU004** | Sugestão de Quebra de Tarefas | `StoryGenerationService`, `AIProcessor` |
| **HU005** | Criação de Roadmap Inicial | `RoadmapService`, `AIProcessor` |
| **HU007** | Análise de Requisitos | `StoryGenerationService`, `AIProcessor` |
| **HU008** | Refinamento de Requisitos | `StoryGenerationService`, `AIProcessor` |
| **HU009** | Sugestões para um Backlog Organizado | `RoadmapService`, `AIProcessor` |

---
*Documentação gerada por **Manus AI**.*
