package pt.joaoccosta.dto;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    @Schema(description = "ID único da venda", example = "1")
    private Integer id;

    @Schema(description = "Data/hora de criação da venda (ISO-8601)", example = "2026-07-22T23:17:34.691Z")
    private Instant createdAt;

    @Schema(description = "Total da venda (soma dos subtotais)", example = "5.00")
    private BigDecimal total;

    @ArraySchema(schema = @Schema(description = "Itens vendidos", implementation = OrderItemResponse.class))
    private List<OrderItemResponse> items;
}
