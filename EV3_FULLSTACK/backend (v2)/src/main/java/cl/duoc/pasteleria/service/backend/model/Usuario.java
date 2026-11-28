package cl.duoc.pasteleria.service.backend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Modelo que representa a un usuario (cliente/administrador) en el sistema")
public class Usuario {

    @Id
    @NotBlank(message = "El RUN es obligatorio.")
    @Pattern(regexp = "^[0-9]{6,8}[0-9Kk]$", message = "El RUN debe ir sin puntos ni guion (ej: 19011022K).")
    @Column(length = 9, nullable = false, unique = true)
    @Schema(description = "RUN sin puntos ni guion, con dígito verificador", example = "19011022K",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String run;

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 50, message = "El nombre no puede superar los 50 caracteres.")
    @Column(length = 50, nullable = false)
    @Schema(description = "Primer nombre", example = "Juan", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @Size(max = 100, message = "Los apellidos no pueden superar los 100 caracteres.")
    @Column(length = 100)
    @Schema(description = "Apellidos", example = "Pérez González")
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio.")
    @Email(message = "El correo no tiene un formato válido.")
    @Size(max = 100, message = "El correo no puede superar los 100 caracteres.")
    @Column(length = 100, nullable = false, unique = true)
    @Schema(description = "Correo electrónico (único)", example = "juan.perez@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String correo;

    // Solo de entrada: nunca se devuelve en el JSON. El largo (4 a 72) se valida en UsuarioService,
    // porque aquí la entidad guarda el hash BCrypt y en el PUT la contraseña puede venir vacía.
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ToString.Exclude
    @Column(nullable = false)
    @Schema(description = "Contraseña en texto plano al crear o cambiar (se guarda cifrada con BCrypt)",
            example = "clave123", accessMode = Schema.AccessMode.WRITE_ONLY)
    private String password;

    @Size(max = 20, message = "El teléfono no puede superar los 20 caracteres.")
    @Column(length = 20)
    @Schema(description = "Teléfono de contacto", example = "+56912345678")
    private String telefono;

    @Size(max = 20, message = "La fecha de nacimiento no puede superar los 20 caracteres.")
    @Column(length = 20)
    @Schema(description = "Fecha de nacimiento (yyyy-MM-dd)", example = "1998-05-21")
    private String fechaNacimiento;

    @NotBlank(message = "El tipo de usuario es obligatorio.")
    @Pattern(regexp = "(?i)^(Administrador|Cliente)$", message = "El tipo de usuario debe ser Administrador o Cliente.")
    @Column(length = 20, nullable = false)
    @Schema(description = "Rol del usuario", example = "Cliente", allowableValues = {"Administrador", "Cliente"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String tipo;

    @Size(max = 100, message = "La región no puede superar los 100 caracteres.")
    @Column(length = 100)
    @Schema(description = "Región de residencia", example = "Región Metropolitana de Santiago")
    private String region;

    @Size(max = 100, message = "La comuna no puede superar los 100 caracteres.")
    @Column(length = 100)
    @Schema(description = "Comuna de residencia", example = "Puente Alto")
    private String comuna;

    @Size(max = 300, message = "La dirección no puede superar los 300 caracteres.")
    @Column(length = 300)
    @Schema(description = "Dirección de despacho", example = "Av. Concha y Toro 1234, depto 56")
    private String direccion;
}
