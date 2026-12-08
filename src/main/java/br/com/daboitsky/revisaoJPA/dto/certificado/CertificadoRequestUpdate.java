package br.com.daboitsky.revisaoJPA.dto.certificado;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record CertificadoRequestUpdate (

        @Positive
        Long produtoId,

        @Positive
        Long numeroEmissao,

        @NotBlank
        String orgaoEmissor,

        @Future
        LocalDate dataValidade
) {}
