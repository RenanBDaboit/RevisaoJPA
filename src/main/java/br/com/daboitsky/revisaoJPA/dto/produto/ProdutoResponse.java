package br.com.daboitsky.revisaoJPA.dto.produto;

import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoResponse;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoResponse;

import java.time.LocalDate;
import java.util.List;

public record ProdutoResponse (
        Long id,
        String numeroSerie,
        String modelo,
        String linhaproducao,
        LocalDate dataFabricacao,
        List<CertificadoResponse> certificados,
        List<DocumentoTecnicoResponse> documentosTecnicos
) {}
