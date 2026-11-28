package cl.duoc.pasteleria.service.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "Credenciales para iniciar sesión")
public class LoginRequest {

    @NotBlank(message = "El correo es obligatorio.")
    @Schema(description = "Correo registrado", example = "admin@duoc.cl")
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria.")
    @Schema(description = "Contraseña", example = "admin123")
    private String password;
}
