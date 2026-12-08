package br.com.daboitsky.revisaoJPA.mapper;

import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoRequest;
import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoResponse;
import br.com.daboitsky.revisaoJPA.entity.Certificado;
import br.com.daboitsky.revisaoJPA.entity.Produto;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class CertificadoMapper {

    public Certificado toEntity (CertificadoRequest request, Produto produto) {
        return Certificado.builder()
                .produto(produto)
                .numeroEmissao(request.numeroEmissao())
                .orgaoEmissor(request.orgaoEmissor())
                .dataEmissao(LocalDate.now())
                .dataValidade(request.dataValidade())
                .build();
    }

    public CertificadoResponse toResponse (Certificado certificado) {
        return new CertificadoResponse(
                certificado.getId(),
                certificado.getProduto().getId(),
                certificado.getNumeroEmissao(),
                certificado.getOrgaoEmissor(),
                certificado.getDataEmissao(),
                certificado.getDataValidade()
        );
    }

    public List<CertificadoResponse> toResponseList (List<Certificado> certificados) {
        return certificados.stream().map(this::toResponse).toList();
    }

    public Certificado toUpdate (Certificado certificado, CertificadoRequestUpdate requestUpdate, Produto produto) {
        certificado.setProduto(produto);
        certificado.setNumeroEmissao(requestUpdate.numeroEmissao());
        certificado.setOrgaoEmissor(requestUpdate.orgaoEmissor());
        certificado.setDataEmissao(LocalDate.now());
        certificado.setDataValidade(requestUpdate.dataValidade());

        return certificado;
    }
}
