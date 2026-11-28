package cl.duoc.pasteleria.service.backend.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Producto del catálogo de la pastelería")
public class Producto {

    @Id
    @NotBlank(message = "El código del producto es obligatorio.")
    @Size(max = 20, message = "El código del producto no puede superar los 20 caracteres.")
    @Column(length = 20, nullable = false, unique = true)
    @Schema(description = "Código único del producto", example = "TC001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String id; // Ej: "TC001", "PI001"

    @NotBlank(message = "El nombre del producto es obligatorio.")
    @Size(max = 100, message = "El nombre del producto no puede superar los 100 caracteres.")
    @Column(length = 100, nullable = false)
    @Schema(description = "Nombre del producto", example = "Torta Cuadrada de Chocolate",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @NotBlank(message = "La categoría es obligatoria.")
    @Size(max = 100, message = "La categoría no puede superar los 100 caracteres.")
    @Column(length = 100, nullable = false)
    @Schema(description = "Categoría del producto", example = "Tortas Cuadradas",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String categoria;

    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres.")
    @Column(length = 500)
    @Schema(description = "Descripción del producto", example = "Deliciosa torta cuadrada de chocolate artesanal.")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio.")
    @PositiveOrZero(message = "El precio no puede ser negativo.")
    @Column(nullable = false)
    @Schema(description = "Precio en pesos chilenos", example = "45000", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double precio;

    @NotNull(message = "El stock es obligatorio.")
    @Min(value = 0, message = "El stock no puede ser negativo.")
    @Column(nullable = false)
    @Schema(description = "Unidades disponibles", example = "20", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @Min(value = 0, message = "El stock crítico no puede ser negativo.")
    @Schema(description = "Stock bajo el cual se considera crítico", example = "5")
    private Integer stockCritico;

    @Size(max = 255, message = "La ruta de la imagen no puede superar los 255 caracteres.")
    @Column(length = 255)
    @Schema(description = "Ruta de la imagen", example = "/Assets/torta cuadrada de chocolate.jpg")
    private String imagen;
}
