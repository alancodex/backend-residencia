package com.manus.usgenerator.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DocumentUploadRequest {
    @NotBlank(message = "O conteúdo do documento não pode ser vazio.")
    private String documentContent;
}
