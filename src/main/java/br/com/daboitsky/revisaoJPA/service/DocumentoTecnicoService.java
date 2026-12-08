package br.com.daboitsky.revisaoJPA.service;

import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoRequest;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoResponse;
import br.com.daboitsky.revisaoJPA.entity.DocumentoTecnico;
import br.com.daboitsky.revisaoJPA.entity.Produto;
import br.com.daboitsky.revisaoJPA.mapper.DocumentoTecnicoMapper;
import br.com.daboitsky.revisaoJPA.repository.DocumentoTecnicoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DocumentoTecnicoService {

    private final DocumentoTecnicoRepository repository;
    private final DocumentoTecnicoMapper mapper;
    private final ProdutoService produtoService;

    public DocumentoTecnicoService(DocumentoTecnicoRepository repository, DocumentoTecnicoMapper mapper, ProdutoService produtoService) {
        this.repository = repository;
        this.mapper = mapper;
        this.produtoService = produtoService;
    }

    public List<DocumentoTecnicoResponse> listar () {
        return mapper.toResponseList(repository.findAll());
    }

    public DocumentoTecnicoResponse buscar (Long id) {
        return mapper.toResponse(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou")));
    }

    public DocumentoTecnicoResponse cadastrar (DocumentoTecnicoRequest request) {
        Produto produto = produtoService.buscarProduto(request.produtoId());

        DocumentoTecnico documentoTecnico = mapper.toEntity(request, produto);
        DocumentoTecnico documentoTecnicoCadastrado = repository.save(documentoTecnico);
        return mapper.toResponse(documentoTecnicoCadastrado);
    }

    public DocumentoTecnicoResponse atualizar (Long id, DocumentoTecnicoRequestUpdate requestUpdate) {
        DocumentoTecnico documentoTecnico = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));
        Produto produto = produtoService.buscarProduto(requestUpdate.produtoId());

        DocumentoTecnico documentoTecnicoAtualizado = mapper.toUpdate(documentoTecnico, requestUpdate, produto);
        return mapper.toResponse(documentoTecnicoAtualizado);
    }

    public void excluir (Long id) {
        DocumentoTecnico documentoTecnico = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));
        repository.delete(documentoTecnico);
    }
}
