package cl.duoc.pasteleria.service.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
@Schema(description = "Carrito de compras que se envía para generar un pedido")
public class CompraRequest {

    @NotEmpty(message = "Tu carrito está vacío.")
    @Valid
    private List<ItemCarritoDTO> items;

    @Data
    @Schema(description = "Línea del carrito: producto y cantidad")
    public static class ItemCarritoDTO {

        @NotBlank(message = "Cada ítem debe indicar el código del producto.")
        @Schema(description = "Código del producto", example = "TC001")
        private String id;

        @NotNull(message = "Cada ítem debe indicar la cantidad.")
        @Min(value = 1, message = "La cantidad mínima por ítem es 1.")
        @Schema(description = "Unidades a comprar", example = "2")
        private Integer quantity;
    }
}
