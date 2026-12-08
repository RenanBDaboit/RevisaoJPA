package br.com.daboitsky.revisaoJPA.dto.certificado;

import java.time.LocalDate;

public record CertificadoResponse(
        Long id,
        Long produtoId,
        Long numeroEmissao,
        String orgaoEmissor,
        LocalDate dataEmissao,
        LocalDate dataValidade
) {}
