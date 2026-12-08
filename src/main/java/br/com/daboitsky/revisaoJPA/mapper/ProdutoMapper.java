package br.com.daboitsky.revisaoJPA.mapper;

import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoRequest;
import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoResponse;
import br.com.daboitsky.revisaoJPA.entity.Produto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProdutoMapper {

    private final CertificadoMapper certificadoMapper;
    private final DocumentoTecnicoMapper documentoTecnicoMapper;

    public ProdutoMapper(CertificadoMapper certificadoMapper, DocumentoTecnicoMapper documentoTecnicoMapper) {
        this.certificadoMapper = certificadoMapper;
        this.documentoTecnicoMapper = documentoTecnicoMapper;
    }

    public Produto toEntity (ProdutoRequest request) {
        return Produto.builder()
                .numeroSerie(request.numeroSerie())
                .modelo(request.modelo())
                .linhaProducao(request.linhaproducao())
                .dataFabricacao(request.dataFabricacao()).build();
    }

    public ProdutoResponse toResponse (Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getNumeroSerie(),
                produto.getModelo(),
                produto.getLinhaProducao(),
                produto.getDataFabricacao(),
                certificadoMapper.toResponseList(produto.getCertificados()),
                documentoTecnicoMapper.toResponseList(produto.getDocumentosTecnicos())
        );
    }

    public List<ProdutoResponse> toResponseList (List<Produto> produtos) {
        return produtos.stream().map(this::toResponse).toList();
    }

    public Produto toUpdate (Produto produto, ProdutoRequestUpdate requestUpdate) {
        produto.setNumeroSerie(requestUpdate.numeroSerie());
        produto.setModelo(requestUpdate.modelo());
        produto.setLinhaProducao(requestUpdate.linhaproducao());
        produto.setDataFabricacao(requestUpdate.dataFabricacao());

        return produto;
    }
}
