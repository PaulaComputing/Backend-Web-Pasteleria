// Login con JWT + Registro público de clientes + renovación del token
package cl.duoc.pasteleria.service.backend.controller;

import cl.duoc.pasteleria.service.backend.dto.AuthResponse;
import cl.duoc.pasteleria.service.backend.dto.LoginRequest;
import cl.duoc.pasteleria.service.backend.model.Usuario;
import cl.duoc.pasteleria.service.backend.repository.UsuarioRepository;
import cl.duoc.pasteleria.service.backend.security.JwtService;
import cl.duoc.pasteleria.service.backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "1. Autenticación", description = "Endpoints para login con JWT, registro de clientes y renovación del token")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener token JWT")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login correcto: devuelve el token y los datos del usuario"),
            @ApiResponse(responseCode = "400", description = "Faltan el correo o la contraseña"),
            @ApiResponse(responseCode = "401", description = "Correo o contraseña incorrectos")
    })
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getCorreo().trim(), request.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "Correo o contraseña incorrectos."));
        }

        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(request.getCorreo().trim()).orElseThrow();
        return ResponseEntity.ok(construirRespuesta(usuario));
    }

    @PostMapping("/registro")
    @Operation(summary = "Registrar un nuevo cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cliente registrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos, RUN o correo ya registrado")
    })
    public ResponseEntity<Map<String, String>> registro(@Valid @RequestBody Usuario nuevo) {
        usuarioService.registrar(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "¡Registro exitoso! Ahora puedes iniciar sesión."));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Renovar el token JWT (requiere un token todavía vigente)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Token renovado"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido o vencido")
    })
    public AuthResponse refresh(Authentication auth) {
        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(auth.getName()).orElseThrow();
        return construirRespuesta(usuario);
    }

    private AuthResponse construirRespuesta(Usuario usuario) {
        String rolNormalizado = usuario.getTipo().toLowerCase(); // "administrador" o "cliente"
        String token = jwtService.generarToken(usuario.getCorreo(), rolNormalizado);

        return AuthResponse.builder()
                .token(token)
                .run(usuario.getRun())
                .correo(usuario.getCorreo())
                .nombre(usuario.getNombre())
                .rol(rolNormalizado)
                .build();
    }
}
