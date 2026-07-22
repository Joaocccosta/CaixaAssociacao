package pt.joaoccosta.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryRequest {

    @NotBlank(message = "Category name cannot be blank")
    @Schema(description = "Nome da categoria", example = "Bebidas", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotNull(message = "Sort order cannot be null")
    @Schema(description = "Ordem de classificação (mais baixo = mais à frente)", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer sortOrder;
}
