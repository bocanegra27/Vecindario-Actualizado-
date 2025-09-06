package com.example.vecindario_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateCommentDto {

    @NotBlank(message = "El contenido del comentario no puede estar vacío.")
    @Size(min = 1, max = 500, message = "El comentario debe tener entre 1 y 500 caracteres.")
    private String content;
}
