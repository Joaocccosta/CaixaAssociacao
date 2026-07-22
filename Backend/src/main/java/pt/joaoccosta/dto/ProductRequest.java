package pt.joaoccosta.dto;

import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @NotNull(message = "Category ID cannot be null")
    @Schema(description = "ID da categoria do produto", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer categoryId;

    @NotBlank(message = "Product name cannot be blank")
    @Schema(description = "Nome do produto", example = "Água 0.5L", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotNull(message = "Price cannot be null")
    @DecimalMin(value = "0.0", inclusive = true, message = "Price must be >= 0")
    @Schema(description = "Preço do produto", example = "1.50", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal price;

    @NotNull(message = "Sort order cannot be null")
    @Schema(description = "Ordem de classificação", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer sortOrder;

    @Schema(description = "Ícone do produto em Base64", example = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String image;
}
