package br.com.daboitsky.revisaoJPA.service;

import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoRequest;
import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoResponse;
import br.com.daboitsky.revisaoJPA.entity.Produto;
import br.com.daboitsky.revisaoJPA.mapper.ProdutoMapper;
import br.com.daboitsky.revisaoJPA.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;

    public ProdutoService(ProdutoRepository repository, ProdutoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ProdutoResponse> listar () {
        return mapper.toResponseList(repository.findAll());
    }

    public ProdutoResponse buscar (Long id) {
        return mapper.toResponse(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou")));
    }

    public Produto buscarProduto (Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));
    }

    public ProdutoResponse cadastrar (ProdutoRequest request) {
        Produto produto = mapper.toEntity(request);
        Produto produtoCadastrado = repository.save(produto);
        return mapper.toResponse(produtoCadastrado);
    }

    public ProdutoResponse atualizar (Long id, ProdutoRequestUpdate requestUpdate) {
        Produto produto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));

        Produto produtoAtualizado = repository.save(mapper.toUpdate(produto, requestUpdate));
        return mapper.toResponse(produtoAtualizado);
    }

    public void excluir (Long id) {
        Produto produto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));

        repository.delete(produto);
    }
}
