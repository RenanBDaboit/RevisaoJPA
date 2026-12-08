package br.com.daboitsky.revisaoJPA.controller;

import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoRequest;
import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.certificado.CertificadoResponse;
import br.com.daboitsky.revisaoJPA.service.CertificadoService;
import ch.qos.logback.core.pattern.util.RegularEscapeUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(
        name = "CertificadoController",
        description = "Gerencia os certificados pelos endpoints"
)
@RestController
@RequestMapping("/api/v1/certificados")
public class CertificadoController {

    private final CertificadoService service;

    public CertificadoController(CertificadoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CertificadoResponse>> listar () {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificadoResponse> buscar (@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping
    public ResponseEntity<CertificadoResponse> cadastrar (@RequestBody @Valid CertificadoRequest request) {
        CertificadoResponse response = service.cadastrar(request);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CertificadoResponse> atualizar (@PathVariable Long id, @RequestBody @Valid CertificadoRequestUpdate requestUpdate) {
        return ResponseEntity.ok(service.atualizar(id, requestUpdate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir (@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
