package pt.joaoccosta.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponse {

    @Schema(description = "ID único da categoria", example = "1")
    private Integer id;

    @Schema(description = "Nome da categoria", example = "Bebidas")
    private String name;

    @Schema(description = "Ordem de classificação", example = "1")
    private Integer sortOrder;

    @Schema(description = "Indica se a categoria está ativa", example = "true")
    private Boolean active;
}
