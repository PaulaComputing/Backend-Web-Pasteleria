// Procesa las compras del Carrito de React y consulta el historial de pedidos
package cl.duoc.pasteleria.service.backend.controller;

import cl.duoc.pasteleria.service.backend.dto.CompraRequest;
import cl.duoc.pasteleria.service.backend.model.Pedido;
import cl.duoc.pasteleria.service.backend.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Tag(name = "4. Pedidos", description = "Procesamiento de compras y descuento de stock")
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    @Operation(summary = "Registrar compra del carrito (Requiere token JWT)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Pedido creado y stock descontado"),
            @ApiResponse(responseCode = "400", description = "Carrito inválido, producto inexistente o stock insuficiente"),
            @ApiResponse(responseCode = "401", description = "Sin sesión o token vencido")
    })
    public ResponseEntity<Pedido> crearPedido(@Valid @RequestBody CompraRequest request, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.procesarCompra(auth.getName(), request));
    }

    @GetMapping("/mis-pedidos")
    @Operation(summary = "Listar los pedidos del usuario autenticado")
    public List<Pedido> misPedidos(Authentication auth) {
        return pedidoService.listarDeUsuario(auth.getName());
    }

    @GetMapping
    @Operation(summary = "Listar el historial completo de pedidos (Solo Administrador)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de pedidos"),
            @ApiResponse(responseCode = "403", description = "No es administrador")
    })
    public List<Pedido> listarPedidos() {
        return pedidoService.listarTodos();
    }
}
