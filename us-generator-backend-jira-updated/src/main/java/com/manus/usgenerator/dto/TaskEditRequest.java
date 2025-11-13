package com.manus.usgenerator.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskEditRequest {
    @NotBlank(message = "O título da tarefa não pode ser vazio.")
    private String title;
    private String description;
    private String assignee;
}
