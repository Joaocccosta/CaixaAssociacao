package pt.joaoccosta.controller;

import pt.joaoccosta.dto.CategoryRequest;
import pt.joaoccosta.dto.CategoryResponse;
import pt.joaoccosta.service.CategoryService;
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
@RequestMapping("/api/categories")
@Tag(name = "Categories", description = "API para gestão de categorias de produtos")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    @Operation(summary = "Criar uma nova categoria", description = "Cria uma nova categoria de produtos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Categoria criada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos")
    })
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoryService.create(request));
    }

    @GetMapping
    @Operation(summary = "Listar categorias", description = "Lista todas as categorias (ativas ou inativas)")
    @ApiResponse(responseCode = "200", description = "Lista de categorias recuperada com sucesso",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class))))
    public ResponseEntity<List<CategoryResponse>> list(
            @Parameter(description = "Incluir categorias inativas (default: false)")
            @RequestParam(required = false) Boolean includeInactive) {
        return ResponseEntity.ok(categoryService.list(includeInactive));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obter detalhe de uma categoria", description = "Retorna os detalhes de uma categoria específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoria encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    public ResponseEntity<CategoryResponse> getById(
            @Parameter(description = "ID da categoria")
            @PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar uma categoria", description = "Atualiza o nome e ordem de classificação de uma categoria")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoria atualizada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    public ResponseEntity<CategoryResponse> update(
            @Parameter(description = "ID da categoria")
            @PathVariable Integer id,
            @Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.ok(categoryService.update(id, request));
    }

    @PatchMapping("/{id}/deactivate")
    @Operation(summary = "Desativar uma categoria", description = "Marca uma categoria como inativa (soft delete)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoria desativada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    public ResponseEntity<CategoryResponse> deactivate(
            @Parameter(description = "ID da categoria")
            @PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.deactivate(id));
    }

    @PatchMapping("/{id}/activate")
    @Operation(summary = "Ativar uma categoria", description = "Marca uma categoria como ativa")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoria ativada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    public ResponseEntity<CategoryResponse> activate(
            @Parameter(description = "ID da categoria")
            @PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.activate(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar uma categoria", description = "Elimina permanentemente uma categoria e todos os seus produtos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Categoria eliminada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID da categoria")
            @PathVariable Integer id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
