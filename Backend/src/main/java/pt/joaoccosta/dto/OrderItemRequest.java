package pt.joaoccosta.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

    @NotNull(message = "Product ID cannot be null")
    @Schema(description = "ID do produto a vender", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer productId;

    @NotNull(message = "Quantity cannot be null")
    @Positive(message = "Quantity must be > 0")
    @Schema(description = "Quantidade de unidades", example = "2", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantity;
}
