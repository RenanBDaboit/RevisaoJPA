package br.com.daboitsky.revisaoJPA.dto.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record ProdutoRequestUpdate(
        @NotBlank
        String numeroSerie,

        @NotBlank
        String modelo,

        @NotBlank
        String linhaproducao,

        @Past
        LocalDate dataFabricacao
) {}
