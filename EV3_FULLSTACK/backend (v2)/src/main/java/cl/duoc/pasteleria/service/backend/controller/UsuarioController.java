// CRUD completo de Usuarios para el panel Administrador
package cl.duoc.pasteleria.service.backend.controller;

import cl.duoc.pasteleria.service.backend.model.Usuario;
import cl.duoc.pasteleria.service.backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "3. Usuarios", description = "Gestión CRUD de usuarios (Solo Administrador)")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    @Operation(summary = "Listar todos los usuarios")
    public List<Usuario> listarTodos() {
        return usuarioService.listar();
    }

    @GetMapping("/{run}")
    @Operation(summary = "Buscar usuario por RUN")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese RUN")
    })
    public ResponseEntity<Usuario> obtenerPorRun(@PathVariable String run) {
        return usuarioService.buscar(run)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear un usuario (Admin o Cliente)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuario creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos, RUN o correo duplicado")
    })
    public ResponseEntity<Usuario> crear(@Valid @RequestBody Usuario usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crear(usuario));
    }

    @PutMapping("/{run}")
    @Operation(summary = "Actualizar datos de un usuario (la contraseña es opcional)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o correo duplicado"),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese RUN")
    })
    public ResponseEntity<Usuario> actualizar(@PathVariable String run, @Valid @RequestBody Usuario datos) {
        return usuarioService.actualizar(run, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{run}")
    @Operation(summary = "Eliminar un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuario eliminado"),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese RUN"),
            @ApiResponse(responseCode = "409", description = "El usuario tiene pedidos asociados")
    })
    public ResponseEntity<Void> eliminar(@PathVariable String run) {
        return usuarioService.eliminar(run)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
