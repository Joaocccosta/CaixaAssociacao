package pt.joaoccosta.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

    @Schema(description = "ID único do produto", example = "1")
    private Integer id;

    @Schema(description = "ID da categoria associada", example = "1")
    private Integer categoryId;

    @Schema(description = "Nome do produto", example = "Água 0.5L")
    private String name;

    @Schema(description = "Preço do produto", example = "1.50")
    private BigDecimal price;

    @Schema(description = "Ordem de classificação", example = "1")
    private Integer sortOrder;

    @Schema(description = "Ícone do produto em Base64", nullable = true)
    private String image;

    @Schema(description = "Indica se o produto está ativo", example = "true")
    private Boolean active;
}
