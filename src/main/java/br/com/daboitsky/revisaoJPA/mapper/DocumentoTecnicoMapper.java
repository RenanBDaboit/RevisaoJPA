package br.com.daboitsky.revisaoJPA.mapper;

import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoRequest;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoResponse;
import br.com.daboitsky.revisaoJPA.entity.DocumentoTecnico;
import br.com.daboitsky.revisaoJPA.entity.Produto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DocumentoTecnicoMapper {
    public DocumentoTecnico toEntity (DocumentoTecnicoRequest request, Produto produto) {
        return DocumentoTecnico.builder()
                .produto(produto)
                .tipo(request.tipo())
                .titulo(request.titulo())
                .urlArquivo(request.urlArquivo())
                .versao(request.versao())
                .build();
    }

    public DocumentoTecnicoResponse toResponse (DocumentoTecnico documentoTecnico) {
        return new DocumentoTecnicoResponse(
                documentoTecnico.getId(),
                documentoTecnico.getProduto().getId(),
                documentoTecnico.getTipo(),
                documentoTecnico.getTitulo(),
                documentoTecnico.getUrlArquivo(),
                documentoTecnico.getVersao()
        );
    }

    public List<DocumentoTecnicoResponse> toResponseList (List<DocumentoTecnico> documentosTecnicos) {
        return documentosTecnicos.stream().map(this::toResponse).toList();
    }

    public DocumentoTecnico toUpdate (DocumentoTecnico documentoTecnico, DocumentoTecnicoRequestUpdate requestUpdate, Produto produto) {
        documentoTecnico.setProduto(produto);
        documentoTecnico.setTipo(requestUpdate.tipo());
        documentoTecnico.setTitulo(requestUpdate.titulo());
        documentoTecnico.setUrlArquivo(requestUpdate.urlArquivo());
        documentoTecnico.setVersao(requestUpdate.versao());

        return documentoTecnico;
    }
}
