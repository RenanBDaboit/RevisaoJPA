package br.com.daboitsky.revisaoJPA.dto.documentoTecnico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record DocumentoTecnicoRequest(

        @Positive
        Long produtoId,

        @NotBlank
        String tipo,

        @NotBlank
        String titulo,
        
        @NotBlank
        String urlArquivo,

        @NotBlank
        String versao
) {}
