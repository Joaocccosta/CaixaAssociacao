package pt.joaoccosta.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponse {

    @Schema(description = "ID único do item de venda", example = "1")
    private Integer id;

    @Schema(description = "ID do produto (pode ser nulo se produto foi deletado)", example = "1", nullable = true)
    private Integer productId;

    @Schema(description = "Snapshot do nome do produto no momento da venda", example = "Água 0.5L")
    private String nameSnapshot;

    @Schema(description = "Snapshot do preço do produto no momento da venda", example = "1.50")
    private BigDecimal priceSnapshot;

    @Schema(description = "Quantidade vendida", example = "2")
    private Integer quantity;

    @Schema(description = "Subtotal (priceSnapshot * quantity)", example = "3.00")
    private BigDecimal subtotal;
}
