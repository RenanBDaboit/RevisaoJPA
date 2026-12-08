package br.com.daboitsky.revisaoJPA.service;

import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoRequest;
import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoResponse;
import br.com.daboitsky.revisaoJPA.entity.Certificado;
import br.com.daboitsky.revisaoJPA.entity.Produto;
import br.com.daboitsky.revisaoJPA.mapper.CertificadoMapper;
import br.com.daboitsky.revisaoJPA.repository.CertificadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CertificadoService {

    private final CertificadoRepository repository;
    private final CertificadoMapper mapper;
    private final ProdutoService produtoService;

    public CertificadoService(CertificadoRepository repository, CertificadoMapper mapper, ProdutoService produtoService) {
        this.repository = repository;
        this.mapper = mapper;
        this.produtoService = produtoService;
    }

    public List<CertificadoResponse> listar () {
        return mapper.toResponseList(repository.findAll());
    }

    public CertificadoResponse buscar (Long id) {
        return mapper.toResponse(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou")));
    }

    public CertificadoResponse cadastrar (CertificadoRequest request) {
        Produto produto = produtoService.buscarProduto(request.produtoId());

        Certificado certificado = mapper.toEntity(request, produto);
        Certificado certificadoCadastrado = repository.save(certificado);
        return mapper.toResponse(certificadoCadastrado);
    }

    public CertificadoResponse atualizar (Long id, CertificadoRequestUpdate requestUpdate) {
        Produto produto = produtoService.buscarProduto(requestUpdate.produtoId());
        Certificado certificado = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));

        Certificado certificadoAtualizado = repository.save(mapper.toUpdate(certificado, requestUpdate, produto));
        return mapper.toResponse(certificadoAtualizado);
    }

    public void excluir(Long id) {
        Certificado certificado = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não achou"));

        repository.delete(certificado);
    }
}
