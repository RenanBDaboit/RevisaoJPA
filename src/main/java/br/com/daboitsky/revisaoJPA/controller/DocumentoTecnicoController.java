package br.com.daboitsky.revisaoJPA.controller;

import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoRequest;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.documentoTecnico.DocumentoTecnicoResponse;
import br.com.daboitsky.revisaoJPA.entity.DocumentoTecnico;
import br.com.daboitsky.revisaoJPA.service.DocumentoTecnicoService;
import ch.qos.logback.core.pattern.util.RegularEscapeUtil;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(
        name = "DocumentoTecnicoController",
        description = "Gerencia os documentos técnicos pelos endpoints"
)
@RestController
@RequestMapping("/api/v1/documentos-tecnicos")
public class DocumentoTecnicoController {

    private final DocumentoTecnicoService service;

    public DocumentoTecnicoController(DocumentoTecnicoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DocumentoTecnicoResponse>> listar () {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentoTecnicoResponse> buscar (@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping
    public ResponseEntity<DocumentoTecnicoResponse> cadastrar (@RequestBody @Valid DocumentoTecnicoRequest request) {
        DocumentoTecnicoResponse response = service.cadastrar(request);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentoTecnicoResponse> atualizar(@PathVariable Long id, @RequestBody @Valid DocumentoTecnicoRequestUpdate requestUpdate) {
        return ResponseEntity.ok(service.atualizar(id, requestUpdate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir (@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
