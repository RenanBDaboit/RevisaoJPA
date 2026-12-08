package br.com.daboitsky.revisaoJPA.controller;

import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoRequest;
import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoRequestUpdate;
import br.com.daboitsky.revisaoJPA.dto.produto.ProdutoResponse;
import br.com.daboitsky.revisaoJPA.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Tag(
        name = "ProdutoController",
        description = "Gerencia os produtos pelos endpoints"
)
@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar produtos",
            description = "Lista todos os produtos cadastrados"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listou com sucesso"
            )
    })
    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> listar () {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(
            summary = "Buscar produto",
            description = "Busca um produto pelo ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Retornou com sucesso o produto"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Formato inválido do ID"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar o produto com o ID"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> buscar (@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @Operation(
            summary = "Cadastrar produto",
            description = "Cadastra um produto com atributos definidos no body"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Produto cadastrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Formato inválido ou falta dos atributos necessários"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno do servidor"
            )
    })
    @PostMapping
    public ResponseEntity<ProdutoResponse> cadastrar (@RequestBody @Valid ProdutoRequest request) {
        ProdutoResponse response = service.cadastrar(request);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @Operation(
            summary = "Atualizar produto",
            description = "Atualiza produto pelo ID com base nos atributos definidos no body"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Atualizou com sucesso o produto"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Formato inválido ou falta dos atributos necessários"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar o produto com o ID"
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizar (@PathVariable Long id, @RequestBody @Valid ProdutoRequestUpdate requestUpdate) {
        return ResponseEntity.ok(service.atualizar(id, requestUpdate));
    }

    @Operation(
            summary = "Excluir produto",
            description = "Exclui produto pelo ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Produto excluído com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Formato inválido do ID"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar o produto com o ID"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir (@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
