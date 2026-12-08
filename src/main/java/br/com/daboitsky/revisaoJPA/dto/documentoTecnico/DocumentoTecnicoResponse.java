package br.com.daboitsky.revisaoJPA.dto.documentoTecnico;

public record DocumentoTecnicoResponse (
        Long id,
        Long produtoId,
        String tipo,
        String titulo,
        String urlArquivo,
        String versao
) {}
