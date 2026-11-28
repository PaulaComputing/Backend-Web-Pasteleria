// CRUD completo de Productos: GET público, POST/PUT/DELETE solo Administrador
package cl.duoc.pasteleria.service.backend.controller;

import cl.duoc.pasteleria.service.backend.model.Producto;
import cl.duoc.pasteleria.service.backend.service.ProductoService;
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
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "2. Productos", description = "Operaciones CRUD del catálogo de la pastelería")
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    @Operation(summary = "Listar todos los productos")
    public List<Producto> listarTodos() {
        return productoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto por su código (ej. TC001)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "No existe un producto con ese código")
    })
    public ResponseEntity<Producto> obtenerPorId(@PathVariable String id) {
        return productoService.buscar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo producto (Solo Administrador)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o código duplicado"),
            @ApiResponse(responseCode = "401", description = "Sin sesión o token vencido"),
            @ApiResponse(responseCode = "403", description = "No es administrador")
    })
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crear(producto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto existente (Solo Administrador)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "No existe un producto con ese código")
    })
    public ResponseEntity<Producto> actualizar(@PathVariable String id, @Valid @RequestBody Producto datos) {
        return productoService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto (Solo Administrador)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado"),
            @ApiResponse(responseCode = "404", description = "No existe un producto con ese código"),
            @ApiResponse(responseCode = "409", description = "El producto tiene pedidos asociados")
    })
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        return productoService.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
