package pt.joaoccosta.controller;

import pt.joaoccosta.dto.ProductRequest;
import pt.joaoccosta.dto.ProductResponse;
import pt.joaoccosta.service.ProductService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "API para gestão de produtos")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @Operation(summary = "Criar um novo produto", description = "Cria um novo produto associado a uma categoria")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Produto criado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.create(request));
    }

    @GetMapping
    @Operation(summary = "Listar produtos", description = "Lista produtos, opcionalmente filtrados por categoria e status ativo")
    @ApiResponse(responseCode = "200", description = "Lista de produtos recuperada com sucesso",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class))))
    public ResponseEntity<List<ProductResponse>> list(
            @Parameter(description = "ID da categoria para filtro (opcional)")
            @RequestParam(required = false) Integer categoryId,
            @Parameter(description = "Incluir produtos inativos (default: false)")
            @RequestParam(required = false) Boolean includeInactive) {
        return ResponseEntity.ok(productService.list(categoryId, includeInactive));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obter detalhe de um produto", description = "Retorna os detalhes de um produto específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<ProductResponse> getById(
            @Parameter(description = "ID do produto")
            @PathVariable Integer id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um produto", description = "Atualiza nome, preço, categoria e ordem de um produto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Produto ou categoria não encontrada")
    })
    public ResponseEntity<ProductResponse> update(
            @Parameter(description = "ID do produto")
            @PathVariable Integer id,
            @Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.update(id, request));
    }

    @PatchMapping("/{id}/deactivate")
    @Operation(summary = "Desativar um produto", description = "Marca um produto como inativo (soft delete)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto desativado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<ProductResponse> deactivate(
            @Parameter(description = "ID do produto")
            @PathVariable Integer id) {
        return ResponseEntity.ok(productService.deactivate(id));
    }

    @PatchMapping("/{id}/activate")
    @Operation(summary = "Ativar um produto", description = "Marca um produto como ativo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto ativado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<ProductResponse> activate(
            @Parameter(description = "ID do produto")
            @PathVariable Integer id) {
        return ResponseEntity.ok(productService.activate(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar um produto", description = "Elimina permanentemente um produto. Os itens de vendas anteriores mantêm os snapshots de nome e preço")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Produto eliminado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID do produto")
            @PathVariable Integer id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
