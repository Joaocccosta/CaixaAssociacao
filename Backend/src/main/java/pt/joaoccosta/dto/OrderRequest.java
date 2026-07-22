package pt.joaoccosta.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    @NotEmpty(message = "Order must have at least one item")
    @Valid
    @Schema(description = "Lista de itens a vender (mínimo 1)", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<OrderItemRequest> items;
}
